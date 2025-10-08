package e45;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.c4;
import java.util.List;
import tw4.u7;

/* loaded from: classes.dex */
public final class c1 implements p53.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d1 f218511a;

    public c1(d1 d1Var) {
        this.f218511a = d1Var;
    }

    @Override // p53.w0
    public final void a(int i16, int i17, List resultList, byte[] bArr) {
        kotlin.jvm.internal.o.g(resultList, "resultList");
        d1 d1Var = this.f218511a;
        AppCompatActivity activity = d1Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d35.o oVar = (d35.o) d05.z.f207384a.a(activity).a(d35.o.class);
        c4 c4Var = oVar.f207935d;
        if (c4Var != null) {
            c4Var.dismiss();
        }
        oVar.f207935d = null;
        m2.j("SendToWeWorkUIC", "onCallback() called with: errorType = [" + i16 + "], errorCode = [" + i17 + "], resultList = [" + resultList + ']', null);
        if (i16 == 0 && i17 == 0) {
            return;
        }
        u7.g(d1Var.getActivity(), d1Var.getString(R.string.h0a));
    }
}
