package cv;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.app.p7;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.w6;
import com.tencent.pigeon.biz.BizShareInfo;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f206307d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizShareInfo f206308e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(WeakReference weakReference, BizShareInfo bizShareInfo) {
        super(1);
        this.f206307d = weakReference;
        this.f206308e = bizShareInfo;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str = (String) obj;
        if (w6.k(str)) {
            WeakReference weakReference = this.f206307d;
            if (weakReference.get() != null) {
                e2 e2Var = e2.f206205a;
                MMActivity mMActivity = (MMActivity) weakReference.get();
                kotlin.jvm.internal.o.d(str);
                Intent intent = new Intent();
                intent.putExtra("Ksnsupload_width", 640);
                intent.putExtra("Ksnsupload_height", 640);
                BizShareInfo bizShareInfo = this.f206308e;
                nt0.i2 i2VarC = nt0.k2.d().c(nt0.k2.a(bizShareInfo.getMsgId()), true);
                Long itemShowType = bizShareInfo.getItemShowType();
                i2VarC.i("_DATA_CENTER_ITEM_SHOW_TYPE", itemShowType != null ? Integer.valueOf((int) itemShowType.longValue()) : null);
                i2VarC.i("_tmpl_webview_transfer_scene", 10);
                p7 p7Var = ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d;
                kotlin.jvm.internal.o.d(mMActivity);
                AppCompatActivity context = mMActivity.getContext();
                p7Var.getClass();
                intent.putExtra("Ksnsupload_type", 0);
                intent.putExtra("sns_kemdia_path", str);
                oq4.l.j(context, "sns", ".ui.SnsUploadUI", intent, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
