package x94;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import nt0.y7;
import wq4.ma6;

/* loaded from: classes.dex */
public class x0 implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r3 f421757a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean[] f421758b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ma6 f421759c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f421760d;

    public x0(r3 r3Var, boolean[] zArr, ma6 ma6Var, Context context) {
        this.f421757a = r3Var;
        this.f421758b = zArr;
        this.f421759c = ma6Var;
        this.f421760d = context;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        this.f421757a.dismiss();
        Boolean boolValueOf = Boolean.valueOf(z16);
        boolean[] zArr = this.f421758b;
        m2.j("MicroMsg.TopStory.TopStoryVideoDataMgr", "jumpToProfile getNow:%s, isCancel:%s", boolValueOf, Boolean.valueOf(zArr[0]));
        if (!zArr[0] && z16) {
            Intent intent = new Intent();
            intent.putExtra("Contact_User", this.f421759c.Z);
            intent.putExtra("biz_profile_tab_type", 1);
            oq4.l.j(this.f421760d, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        }
    }
}
