package qz0;

import android.content.Context;
import android.view.View;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.NeedVerifyQQEvent;
import com.tencent.mm.plugin.account.bind.ui.NeedVerifyQQEventListener;
import com.tencent.mm.ui.applet.SecurityImage;

/* loaded from: classes13.dex */
public class f5 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f341008d;

    /* renamed from: n, reason: collision with root package name */
    public final d5 f341015n;

    /* renamed from: e, reason: collision with root package name */
    public View f341009e = null;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f341010f = null;

    /* renamed from: h, reason: collision with root package name */
    public String f341012h = "";

    /* renamed from: g, reason: collision with root package name */
    public SecurityImage f341011g = null;

    /* renamed from: i, reason: collision with root package name */
    public byte[] f341013i = null;

    /* renamed from: m, reason: collision with root package name */
    public String f341014m = "";

    public f5(Context context, d5 d5Var) {
        this.f341008d = context;
        this.f341015n = d5Var;
    }

    public void a() {
        View viewInflate = View.inflate(this.f341008d, R.layout.cke, null);
        this.f341009e = viewInflate;
        EditText editText = (EditText) viewInflate.findViewById(R.id.mmo);
        editText.setHint(R.string.aii);
        w4 w4Var = new w4(this, editText);
        x4 x4Var = new x4(this);
        Context context = this.f341008d;
        tw4.e1.w(context, context.getString(R.string.aid), null, this.f341009e, w4Var, x4Var);
    }

    public void b() {
        NeedVerifyQQEventListener needVerifyQQEventListener;
        NeedVerifyQQEvent needVerifyQQEvent;
        Runnable runnable;
        rg0.j1.d().s(384, this);
        d5 d5Var = this.f341015n;
        if (d5Var == null || (needVerifyQQEvent = (needVerifyQQEventListener = (NeedVerifyQQEventListener) d5Var).f68859d) == null || (runnable = needVerifyQQEvent.f51862g.f213675b) == null) {
            return;
        }
        needVerifyQQEvent.f51863h.f213770a = false;
        runnable.run();
        needVerifyQQEventListener.f68859d = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0088 A[RETURN] */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r17, int r18, java.lang.String r19, com.tencent.mm.modelbase.n1 r20) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qz0.f5.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
