package su1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.ContextThemeWrapper;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class h implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f359020a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent f359021b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f359022c;

    public h(Context context, Intent intent, int i16) {
        this.f359020a = context;
        this.f359021b = intent;
        this.f359022c = i16;
    }

    public void a(boolean z16) {
        if (z16) {
            Context context = this.f359020a;
            boolean z17 = context instanceof Activity;
            int i16 = this.f359022c;
            Intent intent = this.f359021b;
            if (z17) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i16));
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.k((Activity) context, arrayList.toArray(), "com/tencent/mm/plugin/emojicapture/api/TakeEmojiCapture$1", "onCheckResult", "(Z)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                return;
            }
            if (!(context instanceof ContextThemeWrapper)) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent);
                Collections.reverse(arrayList2);
                ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/emojicapture/api/TakeEmojiCapture$1", "onCheckResult", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/emojicapture/api/TakeEmojiCapture$1", "onCheckResult", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                return;
            }
            Context baseContext = ((ContextThemeWrapper) context).getBaseContext();
            if (baseContext instanceof Activity) {
                Activity activity = (Activity) baseContext;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(Integer.valueOf(i16));
                arrayList3.add(intent);
                Collections.reverse(arrayList3);
                ie0.a.k(activity, arrayList3.toArray(), "com/tencent/mm/plugin/emojicapture/api/TakeEmojiCapture$1", "onCheckResult", "(Z)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                return;
            }
            Context context2 = this.f359020a;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(intent);
            Collections.reverse(arrayList4);
            ie0.a.d(context2, arrayList4.toArray(), "com/tencent/mm/plugin/emojicapture/api/TakeEmojiCapture$1", "onCheckResult", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList4.get(0));
            ie0.a.f(context2, "com/tencent/mm/plugin/emojicapture/api/TakeEmojiCapture$1", "onCheckResult", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }
}
