package p64;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.AbsLabelUserDialog;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class p0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f325397d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b64.f f325398e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f40.c f325399f;

    public p0(View view, b64.f fVar, f40.c cVar) {
        this.f325397d = view;
        this.f325398e = fVar;
        this.f325399f = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        f40.e eVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/util/TextStatusGroupVisibilityHelper$setupGroupIcon$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q0 q0Var = q0.f325403a;
        View view2 = this.f325397d;
        Context context = view2.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        b64.f textStatusItem = this.f325398e;
        kotlin.jvm.internal.o.g(textStatusItem, "textStatusItem");
        b64.f fVarJ = r44.f0.f341985a.H().j(textStatusItem.field_UserName, textStatusItem.field_CreateTime);
        if (textStatusItem.K0() && fVarJ == null) {
            m2.j("MicroMsg.TextStatusGroupVisibilityHelper", "setupGroupIcon: expire replace " + textStatusItem.hashCode(), null);
            fVarJ = textStatusItem;
        }
        m0 m0Var = fVarJ != null ? new m0(fVarJ) : null;
        e40.j jVar = (e40.j) bv4.n0.c(e40.j.class);
        f40.e eVar2 = new f40.e(false, null, 0, false, false, null, 63, null);
        if (fVarJ == null || fVarJ.O0()) {
            eVar = eVar2;
            eVar.f225785a = false;
            m2.j("MicroMsg.TextStatusGroupVisibilityHelper", "createLabelContactDialogBottomTipsConfig: unableShow", null);
        } else {
            boolean zK0 = fVarJ.K0();
            m2.j("MicroMsg.TextStatusGroupVisibilityHelper", "createLabelContactDialogBottomTipsConfig: unableEdit=" + zK0 + ", statusId=" + fVarJ.field_StatusID, null);
            if (zK0) {
                eVar = eVar2;
                eVar.f225785a = true;
                String strR = is4.a.r(a3.f181960a, R.string.md9);
                kotlin.jvm.internal.o.f(strR, "getString(...)");
                eVar.f225786b = strR;
                eVar.f225787c = is4.a.d(a3.f181960a, R.color.f35361a84);
                eVar.f225788d = false;
            } else {
                eVar = eVar2;
                eVar.f225785a = true;
                String strR2 = is4.a.r(a3.f181960a, R.string.md_);
                kotlin.jvm.internal.o.f(strR2, "getString(...)");
                eVar.f225786b = strR2;
                eVar.f225787c = is4.a.d(a3.f181960a, R.color.Link_100);
                eVar.f225788d = true;
            }
            eVar.f225790f = new l0(eVar, context, fVarJ);
        }
        ((d40.k) jVar).getClass();
        kz2.c cVar = new kz2.c(eVar);
        ((d40.k) ((e40.j) bv4.n0.c(e40.j.class))).getClass();
        new AbsLabelUserDialog(context, cVar, m0Var, this.f325399f).show();
        StringBuilder sb6 = new StringBuilder("setupGroupIcon: onClick, statusId=");
        sb6.append(textStatusItem.field_StatusID);
        sb6.append(", hash=");
        sb6.append(textStatusItem.hashCode());
        sb6.append(", db StatusId=");
        sb6.append(fVarJ != null ? fVarJ.field_StatusID : null);
        sb6.append(", isLocal=");
        sb6.append(fVarJ != null ? Boolean.valueOf(fVarJ.O0()) : null);
        sb6.append(", isExpired=");
        sb6.append(fVarJ != null ? Boolean.valueOf(fVarJ.K0()) : null);
        m2.j("MicroMsg.TextStatusGroupVisibilityHelper", sb6.toString(), null);
        f64.o oVar = f64.o.f226133a;
        Context context2 = view2.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        f64.o.g(oVar, context2, 96L, null, this.f325398e, 0L, 0L, 0L, 0L, null, null, 0L, TXLiveConstants.PLAY_WARNING_VIDEO_TIMESTAMP_ROLLBACK, null);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/util/TextStatusGroupVisibilityHelper$setupGroupIcon$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
