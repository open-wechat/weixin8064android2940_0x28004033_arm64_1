package cv;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.c9;
import com.tencent.mm.ui.MMActivity;
import com.tencent.pigeon.biz.BizShareActionResult;
import com.tencent.pigeon.biz.BizShareInfo;
import com.tencent.pigeon.biz.BizShareInfoType;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f206361d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BizShareInfo f206362e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMActivity f206363f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(di5.l lVar, BizShareInfo bizShareInfo, MMActivity mMActivity) {
        super(1);
        this.f206361d = lVar;
        this.f206362e = bizShareInfo;
        this.f206363f = mMActivity;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        Resources resources;
        String string;
        String username = (String) obj;
        kotlin.jvm.internal.o.g(username, "username");
        di5.l lVar = this.f206361d;
        if (lVar != null) {
            lVar.invoke(new BizShareActionResult(1L, Boolean.TRUE));
        }
        BizShareInfo bizShareInfo = this.f206362e;
        Long shareType = bizShareInfo.getShareType();
        if (shareType != null && ((int) shareType.longValue()) == BizShareInfoType.TYPE_IMAGE.ordinal()) {
            e2 e2Var = e2.f206205a;
            if (bizShareInfo.getImgUrl() != null) {
                e2Var.c(bizShareInfo.getImgUrl(), new o1(new WeakReference(this.f206363f), username, bizShareInfo));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFlutterShareMsgHelper", "doDownloadAndSendImageRecentForward img url is null", null);
            }
        } else {
            e2 e2Var2 = e2.f206205a;
            MMActivity mMActivity = this.f206363f;
            c9.a(bizShareInfo.getImgUrl());
            if (mMActivity == null || (resources = mMActivity.getResources()) == null || (string = resources.getString(R.string.f46561za)) == null) {
                str = null;
            } else {
                str = string + bizShareInfo.getTitle();
            }
            ((xp4.j1) ((qo4.o1) bv4.n0.c(qo4.o1.class))).sa(mMActivity, username, str, new t1(bizShareInfo, username, mMActivity), new u1(mMActivity, bizShareInfo), null);
        }
        return oh5.f0.f319900a;
    }
}
