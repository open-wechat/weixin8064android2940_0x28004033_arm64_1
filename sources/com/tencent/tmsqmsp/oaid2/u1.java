package com.tencent.tmsqmsp.oaid2;

import android.text.TextUtils;
import com.tencent.tmsqmsp.oaid2.r;

/* loaded from: classes8.dex */
public final class u1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f202284d;

    public u1(t tVar) {
        this.f202284d = tVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t tVar = this.f202284d;
        try {
            r.a aVarA = r.a(tVar.f202276a);
            if (aVarA == null) {
                if (tVar.f202277b != null) {
                    tVar.f202277b.onResult(false, "", "");
                    return;
                }
                return;
            }
            tVar.f202278c = aVarA.a();
            aVarA.b();
            if (!TextUtils.isEmpty(tVar.f202278c)) {
                tVar.f202279d = true;
            }
            if (tVar.f202277b != null) {
                tVar.f202277b.onResult(tVar.f202279d, "", tVar.f202278c);
            }
        } catch (Throwable unused) {
            if (TextUtils.isEmpty(tVar.f202278c)) {
                tVar.f202279d = false;
            }
            if (tVar.f202277b != null) {
                tVar.f202277b.onResult(tVar.f202279d, "", tVar.f202278c);
            }
        }
    }
}
