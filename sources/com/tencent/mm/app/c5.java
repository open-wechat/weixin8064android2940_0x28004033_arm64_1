package com.tencent.mm.app;

import android.content.Context;
import android.view.View;
import com.tencent.matrix.lifecycle.owners.ProcessUIStartedStateOwner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes11.dex */
public final class c5 {

    /* renamed from: c */
    public static volatile c5 f50673c;

    /* renamed from: a */
    public boolean f50674a;

    /* renamed from: b */
    public final List f50675b = new LinkedList();

    public c5(Context context) {
        this.f50674a = false;
        ProcessUIStartedStateOwner processUIStartedStateOwner = ProcessUIStartedStateOwner.INSTANCE;
        this.f50674a = processUIStartedStateOwner.isForeground();
        processUIStartedStateOwner.addLifecycleCallback(new d5(this));
    }

    public static c5 b() {
        if (f50673c == null) {
            synchronized ("MicroMsg.ProcForegroundDelegate") {
                if (f50673c == null) {
                    throw new IllegalStateException("Call #init() first!");
                }
            }
        }
        return f50673c;
    }

    public static List c() {
        try {
            Class<?> cls = Class.forName("android.view.WindowManagerGlobal");
            Object objInvoke = cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            String[] strArr = (String[]) cls.getDeclaredMethod("getViewRootNames", new Class[0]).invoke(objInvoke, new Object[0]);
            if (strArr != null) {
                ArrayList arrayList = new ArrayList();
                for (String str : strArr) {
                    Object objInvoke2 = cls.getDeclaredMethod("getRootView", String.class).invoke(objInvoke, str);
                    if (objInvoke2 instanceof View) {
                        arrayList.add((View) objInvoke2);
                    }
                }
                return arrayList;
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ProcForegroundDelegate", th6, "getBallInfoListSync fail!", new Object[0]);
        }
        return Collections.emptyList();
    }

    public void a(e5 e5Var) {
        synchronized (this.f50675b) {
            if (!((LinkedList) this.f50675b).contains(e5Var)) {
                ((LinkedList) this.f50675b).add(e5Var);
            }
        }
    }

    public void d(e5 e5Var) {
        synchronized (this.f50675b) {
            ListIterator listIterator = this.f50675b.listIterator();
            while (listIterator.hasNext()) {
                if (((e5) listIterator.next()) == e5Var) {
                    listIterator.remove();
                }
            }
        }
    }
}
