package tw4;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class m7 implements com.tencent.mm.ui.widget.snackbar.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f367727a;

    public m7(Context context) {
        this.f367727a = context;
    }

    @Override // com.tencent.mm.ui.widget.snackbar.g
    public void a() {
        Context context = this.f367727a;
        if (s3.h.e((Activity) context, "android.permission.READ_EXTERNAL_STORAGE")) {
            ql3.f.INSTANCE.idkeyStat(462L, 22L, 1L, true);
            s3.h.d((Activity) context, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 32767);
        } else {
            Context context2 = this.f367727a;
            e1.B(context2, context2.getString(R.string.hhr), context.getString(R.string.hht), context.getString(R.string.g6z), context.getString(R.string.f46319sg), false, new k7(this), new l7(this));
        }
    }
}
