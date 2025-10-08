package f54;

import android.content.Context;
import android.view.View;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import lq1.v;
import r44.f0;

/* loaded from: classes10.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z54.a f226009d;

    /* renamed from: e */
    public final /* synthetic */ h0 f226010e;

    /* renamed from: f */
    public final /* synthetic */ String f226011f;

    /* renamed from: g */
    public final /* synthetic */ c f226012g;

    /* renamed from: h */
    public final /* synthetic */ Context f226013h;

    public b(z54.a aVar, h0 h0Var, String str, c cVar, Context context) {
        this.f226009d = aVar;
        this.f226010e = h0Var;
        this.f226011f = str;
        this.f226012g = cVar;
        this.f226013h = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/convert/like/CommentHistoryItemConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z54.a aVar = this.f226009d;
        b64.d dVar = aVar.f442002d;
        int i16 = dVar.field_HasBeenDeleted;
        h0 h0Var = this.f226010e;
        if (i16 == 1) {
            h0Var.f292782d = "";
        }
        String str = dVar.field_TextStatusOwnerUserName;
        boolean zB = str == null ? false : o.b(str, tf1.a.a());
        c cVar = this.f226012g;
        String statusId = this.f226011f;
        if (zB) {
            j54.a aVarH = f0.f341985a.H();
            o.f(statusId, "$statusId");
            b64.f fVarR = aVarH.r(statusId);
            StringBuilder sb6 = new StringBuilder("item onClick self, ");
            sb6.append(statusId);
            sb6.append(", exist=");
            sb6.append(fVarR != null);
            m2.j("MicroMsg.TextStatus.CommentHistoryItemConvert", sb6.toString(), null);
            if (fVarR != null) {
                String field_TextStatusOwnerUserName = aVar.f442002d.field_TextStatusOwnerUserName;
                o.f(field_TextStatusOwnerUserName, "field_TextStatusOwnerUserName");
                cVar.n(field_TextStatusOwnerUserName, fVarR, (String) h0Var.f292782d);
            } else {
                Context context = this.f226013h;
                o.f(context, "$context");
                String field_TextStatusId = aVar.f442002d.field_TextStatusId;
                o.f(field_TextStatusId, "field_TextStatusId");
                cVar.p(context, field_TextStatusId, (String) h0Var.f292782d);
            }
        } else {
            j54.a aVarH2 = f0.f341985a.H();
            o.f(statusId, "$statusId");
            b64.f fVarR2 = aVarH2.r(statusId);
            StringBuilder sb7 = new StringBuilder("item onClick owner=");
            sb7.append(aVar.f442002d.field_TextStatusOwnerUserName);
            sb7.append(", ");
            sb7.append(statusId);
            sb7.append(", exist=");
            sb7.append(fVarR2 != null);
            m2.j("MicroMsg.TextStatus.CommentHistoryItemConvert", sb7.toString(), null);
            if (fVarR2 == null) {
                cVar.o(cVar.f226032f);
                ((kq1.a) ((v) n0.c(v.class))).yc("textstatus_expire_cannot_view_toast", "view_exp", new HashMap(), 28809);
            } else {
                String field_TextStatusOwnerUserName2 = aVar.f442002d.field_TextStatusOwnerUserName;
                o.f(field_TextStatusOwnerUserName2, "field_TextStatusOwnerUserName");
                cVar.n(field_TextStatusOwnerUserName2, fVarR2, (String) h0Var.f292782d);
            }
        }
        m2.j("MicroMsg.TextStatus.CommentHistoryItemConvert", "onBindViewHolder: refCommentId:" + ((String) h0Var.f292782d) + ' ', null);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/convert/like/CommentHistoryItemConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
