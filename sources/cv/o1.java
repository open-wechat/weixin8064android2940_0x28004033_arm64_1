package cv;

import android.content.res.Resources;
import android.graphics.Bitmap;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.c9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.w6;
import com.tencent.pigeon.biz.BizShareInfo;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ WeakReference f206295d;

    /* renamed from: e */
    public final /* synthetic */ String f206296e;

    /* renamed from: f */
    public final /* synthetic */ BizShareInfo f206297f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(WeakReference weakReference, String str, BizShareInfo bizShareInfo) {
        super(1);
        this.f206295d = weakReference;
        this.f206296e = str;
        this.f206297f = bizShareInfo;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        String str = (String) obj;
        if (w6.k(str)) {
            WeakReference weakReference = this.f206295d;
            if (weakReference.get() != null) {
                e2 e2Var = e2.f206205a;
                MMActivity mMActivity = (MMActivity) weakReference.get();
                kotlin.jvm.internal.o.d(str);
                c9.a(this.f206297f.getImgUrl());
                kotlin.jvm.internal.o.d(mMActivity);
                AppCompatActivity context = mMActivity.getContext();
                String str2 = this.f206296e;
                s1 s1Var = new s1(str2, context, str);
                Bitmap bitmapD0 = com.tencent.mm.sdk.platformtools.x.d0(str);
                ((xp4.j1) ((qo4.o1) bv4.n0.c(qo4.o1.class))).getClass();
                xp4.h1 h1Var = new xp4.h1(context);
                h1Var.l(str2);
                h1Var.g(Boolean.TRUE);
                h1Var.j(R.string.ya);
                h1Var.d(bitmapD0, 3);
                String string = context.getResources().getString(R.string.i27);
                is4.a.b(context, (int) (is4.a.q(context) * 20.0f));
                if (!x8.K0(string)) {
                    h1Var.f425979b.f198396b.f198315a = ((nt1.b) ((qt1.r) bv4.n0.c(qt1.r.class))).da(context, string.toString());
                }
                h1Var.a(s1Var);
                h1Var.k();
            }
        }
        return oh5.f0.f319900a;
    }
}
