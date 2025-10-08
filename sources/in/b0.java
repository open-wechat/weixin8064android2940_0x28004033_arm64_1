package in;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class b0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vy4.a f271130d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f271131e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qn4.c f271132f;

    public b0(vy4.a aVar, Context context, qn4.c cVar) {
        this.f271130d = aVar;
        this.f271131e = context;
        this.f271132f = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        bn4.b bVarM;
        String string;
        bn4.b bVarM2;
        String string2;
        String strY1;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatting/viewfactory/ChattingRecordView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vy4.a aVar = this.f271130d;
        long jK = aVar.k();
        Context context = this.f271131e;
        String strG0 = null;
        if (jK > 0) {
            Intent intent = new Intent();
            intent.putExtra("key_detail_info_id", aVar.k());
            intent.putExtra("record_show_share", false);
            intent.putExtra("prePublishId", "msgrecord_detail");
            oq4.l.j(context, "record", ".ui.FavRecordDetailUI", intent, null);
        } else if (aVar.getLong(aVar.f25376d + 0) > 0) {
            if (((gs.m) ((hs.b0) bv4.n0.c(hs.b0.class))).Ra(aVar.getString(aVar.f25376d + 1))) {
                i8 i8VarM = sn0.g0.U0.m(new g73.a(aVar.getLong(aVar.f25376d + 0), aVar.getString(aVar.f25376d + 1)));
                rs.f fVar = new rs.f();
                fVar.z(aVar.getLong(aVar.f25376d + 0));
                fVar.B(Long.valueOf(i8VarM != null ? i8VarM.P0() : 0L));
                String strV0 = i8VarM != null ? i8VarM.V0() : null;
                boolean z16 = x8.f182599a;
                if (strV0 == null) {
                    strV0 = "";
                }
                fVar.C(strV0);
                if (i8VarM != null && (strY1 = i8VarM.Y1()) != null) {
                    strG0 = strY1;
                } else if (i8VarM != null) {
                    strG0 = i8VarM.G0();
                }
                if (strG0 == null) {
                    strG0 = "";
                }
                fVar.A(strG0);
                fVar.y(3);
                fVar.E(false);
                Intent intent2 = new Intent();
                intent2.setClassName(context, "com.tencent.mm.feature.appmsg.ui.RecordDetailUI");
                intent2.putExtra("params", fVar.toJson().toString());
                Context context2 = this.f271131e;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent2);
                Collections.reverse(arrayList2);
                ie0.a.d(context2, arrayList2.toArray(), "com/tencent/mm/chatting/viewfactory/ChattingRecordView$onUpdateViewModel$1$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context2.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(context2, "com/tencent/mm/chatting/viewfactory/ChattingRecordView$onUpdateViewModel$1$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else {
                Intent intent3 = new Intent();
                intent3.putExtra("message_id", aVar.getLong(aVar.f25376d + 0));
                intent3.putExtra("message_talker", aVar.getString(aVar.f25376d + 1));
                bn4.b bVarM3 = this.f271132f.m();
                if (bVarM3 == null || (string2 = bVarM3.getString(bVarM3.f17155e + 43)) == null) {
                    string2 = "";
                }
                intent3.putExtra("record_xml", string2);
                intent3.putExtra("record_show_share", false);
                oq4.l.j(context, "record", ".ui.RecordMsgDetailUI", intent3, null);
            }
        } else if (((gs.m) ((hs.b0) bv4.n0.c(hs.b0.class))).Ra(aVar.getString(aVar.f25376d + 1))) {
            rs.f fVar2 = new rs.f();
            fVar2.y(3);
            qn4.c cVarM = aVar.m();
            if (cVarM == null || (bVarM2 = cVarM.m()) == null || (string = bVarM2.getString(bVarM2.f17155e + 43)) == null) {
                string = "";
            }
            fVar2.D(string);
            fVar2.E(false);
            Intent intent4 = new Intent();
            intent4.setClassName(context, "com.tencent.mm.feature.appmsg.ui.RecordDetailUI");
            intent4.putExtra("params", fVar2.toJson().toString());
            Context context3 = this.f271131e;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent4);
            Collections.reverse(arrayList3);
            ie0.a.d(context3, arrayList3.toArray(), "com/tencent/mm/chatting/viewfactory/ChattingRecordView$onUpdateViewModel$1$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context3.startActivity((Intent) arrayList3.get(0));
            ie0.a.f(context3, "com/tencent/mm/chatting/viewfactory/ChattingRecordView$onUpdateViewModel$1$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            Intent intent5 = new Intent();
            qn4.c cVarM2 = aVar.m();
            intent5.putExtra("record_xml", (cVarM2 == null || (bVarM = cVarM2.m()) == null) ? null : bVarM.getString(bVarM.f17155e + 43));
            intent5.putExtra("record_show_share", false);
            intent5.putExtra("from_scene", 3);
            oq4.l.j(context, "record", ".ui.RecordMsgDetailUI", intent5, null);
        }
        ie0.a.h(this, "com/tencent/mm/chatting/viewfactory/ChattingRecordView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
