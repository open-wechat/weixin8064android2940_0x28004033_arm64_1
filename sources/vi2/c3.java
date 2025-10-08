package vi2;

import android.content.Intent;
import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.post.PostMainUIC;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.ui.MMActivity;
import dz0.w6;
import java.util.Collection;
import java.util.LinkedList;
import org.json.JSONArray;
import pp2.f5;

/* loaded from: classes.dex */
public final class c3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382210d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(PostMainUIC postMainUIC) {
        super(1);
        this.f382210d = postMainUIC;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        FinderAuthInfo finderAuthInfo;
        if (((Boolean) obj).booleanValue()) {
            PostMainUIC postMainUIC = this.f382210d;
            AppCompatActivity activity = postMainUIC.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            r4 r4Var = (r4) d05.z.f207384a.a(activity).a(r4.class);
            a3 a3Var = new a3(postMainUIC);
            r4Var.getClass();
            boolean z16 = false;
            if (((Number) ((o32.g) ((oh5.n) a20.Z2).getValue()).p()).intValue() == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.PostRealNameAuthUIC", "[isNeedAuth] disable, no need auth", null);
            } else {
                b32.s1 s1VarB = b32.h.f11556a.b(np2.c.e(r4Var.getActivity()));
                if ((s1VarB == null || (finderAuthInfo = s1VarB.field_authInfo) == null || finderAuthInfo.getAuthIconType() != 2) ? false : true) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.PostRealNameAuthUIC", "[isNeedAuth] enterprise account, no need auth", null);
                } else {
                    boolean zJe = ((w6) ((f5) bv4.n0.c(f5.class))).Je();
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.PostRealNameAuthUIC", "[isNeedAuth] hasPosted:" + zJe, null);
                    z16 = zJe ^ true;
                }
            }
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.PostRealNameAuthUIC", "[gotoRealNameAuth]", null);
                Intent intent = new Intent();
                intent.putExtra("intent_appid", "wxd6fc9057fee8b782");
                LinkedList linkedList = new LinkedList();
                linkedList.add("8,578");
                intent.putExtra("intent_category_id", new JSONArray((Collection) linkedList).toString());
                intent.putExtra("intent_auth_type", 1);
                intent.putExtra("id_ui_theme", 1);
                intent.putExtra("intent_app_name", r4Var.getActivity().getResources().getString(R.string.f47868ev4));
                AppCompatActivity activity2 = r4Var.getActivity();
                MMActivity mMActivity = activity2 instanceof MMActivity ? (MMActivity) activity2 : null;
                if (mMActivity != null) {
                    mMActivity.mmSetOnActivityResultCallback(new q4(a3Var));
                }
                oq4.l.n(r4Var.getContext(), "appbrand", ".ui.autofill.AppBrandIDCardUI", intent, 30001);
            } else {
                a3Var.invoke(Boolean.TRUE);
            }
        }
        return oh5.f0.f319900a;
    }
}
