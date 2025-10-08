package com.tencent.kinda.framework.widget.tools;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.framework.app.UIPageFragmentActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;

/* loaded from: classes10.dex */
public class KindaContext {
    private static final String TAG = "KindaContext";
    private static final Stack<WeakReference<Context>> sContextStack = new Stack<>();
    private static final Stack<KindaBackContextObject> sBackupContextStack = new Stack<>();

    public static void backupStack() {
        sBackupContextStack.removeAllElements();
        Iterator<WeakReference<Context>> it = sContextStack.iterator();
        while (it.hasNext()) {
            sBackupContextStack.add(new KindaBackContextObject(it.next(), false));
        }
    }

    private static void clearNullContextOfStack() {
        Stack<WeakReference<Context>> stack = sContextStack;
        if (stack == null || stack.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<WeakReference<Context>> it = stack.iterator();
        while (it.hasNext()) {
            WeakReference<Context> next = it.next();
            if (next.get() == null) {
                arrayList.add(next);
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            WeakReference weakReference = (WeakReference) it5.next();
            sContextStack.remove(weakReference);
            m2.j(TAG, "clearNullContextOfStack sContextStack.remove:[" + weakReference.get() + "]", null);
        }
    }

    public static Context get() {
        return getUsableContext();
    }

    public static Stack<KindaBackContextObject> getBackupContextStack() {
        return sBackupContextStack;
    }

    public static Stack<WeakReference<Context>> getContextStack() {
        return sContextStack;
    }

    public static Activity getTargetWebUIActivity(String str, String str2) {
        Activity activity;
        Intent intent;
        if (x8.K0(str) || x8.K0(str2)) {
            m2.e(TAG, "rawurl or fromkindaid is null, return", null);
            return null;
        }
        Stack<WeakReference<Context>> stack = sContextStack;
        if (stack == null) {
            m2.e(TAG, "KindaContext is null then return case3", null);
            return null;
        }
        clearNullContextOfStack();
        if (stack.size() == 0) {
            m2.e(TAG, "KindaContext is stack is null then return case4", null);
            return null;
        }
        Stack stack2 = new Stack();
        stack2.addAll(stack);
        Context context = null;
        while (true) {
            if (stack2.empty()) {
                activity = null;
                break;
            }
            WeakReference weakReference = (WeakReference) stack2.pop();
            if (weakReference != null) {
                context = (Context) weakReference.get();
            }
            if (context instanceof Activity) {
                activity = (Activity) context;
                if (!activity.isFinishing() && (intent = activity.getIntent()) != null) {
                    String stringExtra = intent.getStringExtra("rawUrl");
                    String stringExtra2 = intent.getStringExtra("kFromKindaId");
                    if (!x8.K0(stringExtra) && !x8.K0(stringExtra2) && stringExtra.equals(str) && stringExtra2.equals(str2)) {
                        m2.j(TAG, "find match webui", null);
                        break;
                    }
                }
            }
        }
        m2.j(TAG, "getTargetWebUIActivity finally return [" + activity + "]", null);
        return activity;
    }

    public static Activity getTopActivity() {
        Activity activity;
        Stack<WeakReference<Context>> stack = sContextStack;
        if (stack == null) {
            m2.e(TAG, "KindaContext is null then return case3", null);
            return null;
        }
        clearNullContextOfStack();
        if (stack.size() == 0) {
            m2.e(TAG, "KindaContext is stack is null then return case4", null);
            return null;
        }
        Stack stack2 = new Stack();
        stack2.addAll(stack);
        Context context = null;
        while (true) {
            if (stack2.empty()) {
                activity = null;
                break;
            }
            WeakReference weakReference = (WeakReference) stack2.pop();
            if (weakReference != null) {
                context = (Context) weakReference.get();
            }
            if (context instanceof Activity) {
                activity = (Activity) context;
                if (!activity.isFinishing()) {
                    break;
                }
            }
        }
        m2.j(TAG, "getTopActivity finally return [" + activity + "]", null);
        return activity;
    }

    public static Activity getTopOrUIPageFragmentActivity() {
        return getTopOrUIPageFragmentActivity("");
    }

    private static Context getUsableContext() {
        Stack<WeakReference<Context>> stack = sContextStack;
        if (stack == null) {
            m2.e(TAG, "The sContextStack is null then getUsableContext return null! case1", null);
            return null;
        }
        clearNullContextOfStack();
        String strPrintContextStack = printContextStack();
        if (stack.size() == 0) {
            m2.e(TAG, "The sContextStack is empty, so that return null! case2", null);
            return null;
        }
        WeakReference<Context> weakReferencePeek = stack.peek();
        Context usableContext = weakReferencePeek != null ? weakReferencePeek.get() : null;
        if (usableContext instanceof Activity) {
            Activity activity = (Activity) usableContext;
            if (activity.isFinishing()) {
                stack.pop();
                m2.j(TAG, "getUsableContext\uff0csContextStack.pop:[" + activity + "]", null);
                usableContext = getUsableContext();
            }
        }
        if (usableContext == null) {
            m2.e(TAG, "getUsableContext get null and the sContextStack before call\uff1a" + strPrintContextStack, null);
        } else {
            m2.j(TAG, "getUsableContext get value\uff1a" + usableContext, null);
        }
        return usableContext;
    }

    private static void init() {
        m2.j(TAG, "KindaContext has finish init.", null);
    }

    public static void initStack() {
        init();
    }

    public static void popToContext(Context context) {
        boolean z16;
        Stack<WeakReference<Context>> stack;
        if (context == null) {
            return;
        }
        Iterator<WeakReference<Context>> it = sContextStack.iterator();
        while (true) {
            if (!it.hasNext()) {
                z16 = false;
                break;
            }
            WeakReference<Context> next = it.next();
            if (next.get() != null && context == next.get()) {
                z16 = true;
                break;
            }
        }
        if (z16) {
            do {
                stack = sContextStack;
                WeakReference<Context> weakReferencePeek = stack.peek();
                if (weakReferencePeek != null && weakReferencePeek.get() == context) {
                    m2.j(TAG, "popToContext break", null);
                    return;
                }
                stack.pop();
                m2.j(TAG, "popToContext pop context\uff1a" + ((weakReferencePeek == null || weakReferencePeek.get() == null) ? "null" : weakReferencePeek.toString()), null);
            } while (stack.size() > 0);
        }
    }

    private static String printContextStack() {
        StringBuilder sb6 = new StringBuilder("\n\t");
        Iterator<WeakReference<Context>> it = sContextStack.iterator();
        while (it.hasNext()) {
            Context context = it.next().get();
            if (context != null) {
                sb6.append(context.toString());
                sb6.append("\n\t");
            } else {
                sb6.append("null\n\t");
            }
        }
        return sb6.toString();
    }

    public static Activity getTopOrUIPageFragmentActivity(String str) {
        Activity activity;
        Stack<WeakReference<Context>> stack = sContextStack;
        if (stack == null) {
            m2.e(TAG, "KindaContext is null then return case1", null);
            return null;
        }
        clearNullContextOfStack();
        if (stack.size() == 0) {
            m2.e(TAG, "KindaContext is stack is null then return case2", null);
            return null;
        }
        Stack stack2 = new Stack();
        stack2.addAll(stack);
        Context context = null;
        Activity activity2 = null;
        while (true) {
            if (stack2.empty()) {
                activity = null;
                break;
            }
            WeakReference weakReference = (WeakReference) stack2.pop();
            if (weakReference != null) {
                context = (Context) weakReference.get();
            }
            if (context instanceof Activity) {
                Activity activity3 = (Activity) context;
                if (activity3.isFinishing()) {
                    continue;
                } else {
                    if (activity2 == null) {
                        activity2 = activity3;
                    }
                    if (activity3 instanceof UIPageFragmentActivity) {
                        activity = (UIPageFragmentActivity) activity3;
                        break;
                    }
                }
            }
        }
        if ((x8.K0(str) || activity2 == null || !str.equals(activity2.getClass().getName())) && activity != null) {
            activity2 = activity;
        }
        m2.j(TAG, "getTopOrUIPageFragmentActivity finally return [" + activity2 + "]", null);
        return activity2;
    }
}
