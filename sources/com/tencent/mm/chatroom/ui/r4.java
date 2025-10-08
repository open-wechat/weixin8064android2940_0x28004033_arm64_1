package com.tencent.mm.chatroom.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class r4 extends ns4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f61498d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.roomsdk.model.factory.a f61499e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ModRemarkRoomNameUI f61500f;

    public r4(ModRemarkRoomNameUI modRemarkRoomNameUI, String str, com.tencent.mm.roomsdk.model.factory.a aVar) {
        this.f61500f = modRemarkRoomNameUI;
        this.f61498d = str;
        this.f61499e = aVar;
    }

    @Override // ns4.b
    public void a(int i16, int i17, String str, ns4.b bVar) {
        ModRemarkRoomNameUI modRemarkRoomNameUI = this.f61500f;
        if (i17 == 0) {
            co.a.makeText(modRemarkRoomNameUI, modRemarkRoomNameUI.getString(R.string.f46558z7), 0).show();
            com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(modRemarkRoomNameUI.f60894p);
            if (e2VarG0 != null) {
                e2VarG0.field_chatroomname = modRemarkRoomNameUI.f60894p;
                e2VarG0.field_selfDisplayName = this.f61498d;
                ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().update(e2VarG0, new String[0]);
                modRemarkRoomNameUI.finish();
                return;
            }
            return;
        }
        this.f61499e.a();
        AppCompatActivity context = modRemarkRoomNameUI.getContext();
        String str2 = this.f314071c;
        String string = modRemarkRoomNameUI.getString(R.string.f46362to);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str2 == null) {
            str2 = string;
        }
        co.a.makeText(context, str2, 1).show();
    }
}
