package t35;

import android.content.Intent;
import android.view.View;
import bv4.n0;
import c75.s0;
import com.tencent.mm.autogen.mmdata.rpt.ViewRoomDescTipsStruct;
import com.tencent.mm.storage.e2;
import java.util.ArrayList;
import nt0.s1;
import rg0.j1;

/* loaded from: classes7.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f360672d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f360673e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f360674f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s0 f360675g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ u35.c f360676h;

    public g(String str, boolean z16, boolean z17, s0 s0Var, u35.c cVar) {
        this.f360672d = str;
        this.f360673e = z16;
        this.f360674f = z17;
        this.f360675g = s0Var;
        this.f360676h = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        long j16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tipsbar/convert/ChatRoomNotifyTipsBarConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        String str = this.f360672d;
        intent.putExtra("RoomInfo_Id", str);
        intent.putExtra("room_notice", s1.d(str));
        intent.putExtra("room_notice_xml", s1.g(str));
        intent.putExtra("room_notice_publish_time", s1.f(str));
        intent.putExtra("room_notice_editor", s1.e(str));
        intent.putExtra("from_scene", 2);
        e2 e2VarG0 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(str);
        kotlin.jvm.internal.o.f(e2VarG0, "get(...)");
        boolean z16 = this.f360673e;
        intent.putExtra("Is_RoomOwner", z16);
        boolean z17 = this.f360674f;
        intent.putExtra("Is_RoomManager", z17);
        intent.putExtra("room_member_count", e2VarG0.field_memberCount);
        ((com.tencent.mm.plugin.announcement.w) ((b11.e) n0.c(b11.e.class))).ga(this.f360675g.f20431e, intent);
        ViewRoomDescTipsStruct viewRoomDescTipsStruct = new ViewRoomDescTipsStruct();
        viewRoomDescTipsStruct.p(str);
        viewRoomDescTipsStruct.f58715f = e2VarG0.field_memberCount;
        if (z16) {
            j16 = 1;
        } else {
            j16 = z17 ? 2 : 0;
        }
        viewRoomDescTipsStruct.f58714e = j16;
        viewRoomDescTipsStruct.q("" + e2VarG0.field_chatroomnoticePublishTime);
        viewRoomDescTipsStruct.f58716g = 23L;
        viewRoomDescTipsStruct.k();
        this.f360676h.f369713e = 1;
        ie0.a.h(this, "com/tencent/mm/ui/tipsbar/convert/ChatRoomNotifyTipsBarConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
