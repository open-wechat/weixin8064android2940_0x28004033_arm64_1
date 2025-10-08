package wm2;

import android.content.res.Resources;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderExtendReadingEditView;
import com.tencent.mm.plugin.finder.view.FinderExtendReadingView;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.ui.widget.dialog.r3;
import g32.n4;
import java.util.Map;

/* loaded from: classes2.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f393584d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f393585e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f393586f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f393587g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f393588h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f393589i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ FinderJumpInfo f393590m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f393591n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(n nVar, int i16, String str, String str2, int i17, int i18, FinderJumpInfo finderJumpInfo, String str3) {
        super(0);
        this.f393584d = nVar;
        this.f393585e = i16;
        this.f393586f = str;
        this.f393587g = str2;
        this.f393588h = i17;
        this.f393589i = i18;
        this.f393590m = finderJumpInfo;
        this.f393591n = str3;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        n nVar = this.f393584d;
        r3 r3Var = nVar.f393634o;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        nVar.f393634o = null;
        Map map = n4.f235582a;
        io2.p pVar = nVar.f393629g;
        FinderExtendReadingView finderExtendReadingView = nVar.f393633n;
        int i16 = this.f393585e;
        if (i16 == 0) {
            String link = finderExtendReadingView.getLink();
            if (kotlin.jvm.internal.o.b(link != null ? wk5.n0.q0(link).toString() : null, this.f393586f)) {
                this.f393584d.d(this.f393586f, this.f393587g, this.f393588h, this.f393589i, this.f393590m);
                pVar.a();
            }
        } else {
            String errMsg = nVar.f393626d.getResources().getString(R.string.cu9);
            kotlin.jvm.internal.o.f(errMsg, "getString(...)");
            if (i16 == -4054) {
                String str = this.f393591n;
                if (!(str == null || str.length() == 0)) {
                    errMsg = str;
                }
            }
            pVar.getClass();
            kotlin.jvm.internal.o.g(errMsg, "errMsg");
            FinderExtendReadingEditView finderExtendReadingEditView = pVar.f271733g;
            finderExtendReadingEditView.getClass();
            TextView textView = finderExtendReadingEditView.f123257o;
            textView.setText(errMsg);
            textView.setVisibility(0);
            textView.setTextColor(finderExtendReadingEditView.getContext().getResources().getColor(R.color.Red_100));
            finderExtendReadingView.b();
        }
        return oh5.f0.f319900a;
    }
}
