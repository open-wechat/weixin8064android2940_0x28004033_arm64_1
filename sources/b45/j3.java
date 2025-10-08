package b45;

import android.content.Intent;
import com.tencent.mm.ui.transmit.SelectConversationUI;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes7.dex */
public class j3 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f12148a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f12149b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f12150c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String[] f12151d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f12152e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f12153f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Intent f12154g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12155h;

    public j3(SelectConversationUI selectConversationUI, String str, String str2, String str3, String[] strArr, List list, String str4, Intent intent) {
        this.f12155h = selectConversationUI;
        this.f12148a = str;
        this.f12149b = str2;
        this.f12150c = str3;
        this.f12151d = strArr;
        this.f12152e = list;
        this.f12153f = str4;
        this.f12154g = intent;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        SelectConversationUI selectConversationUI = this.f12155h;
        selectConversationUI.hideVKB();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectConversationUI", "dealRetransmitFromAppBrandNotifyGroupMembers bOk:%b", Boolean.valueOf(z16));
        Intent intent = this.f12154g;
        if (!z16) {
            int i17 = SelectConversationUI.f197614v2;
            selectConversationUI.S7(0, intent);
            selectConversationUI.finish();
            return;
        }
        Integer numValueOf = Integer.valueOf(this.f12151d.length);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectConversationUI", "dealRetransmitFromAppBrandNotifyGroupMembers customText:%s, weAppSourceUsername:%s atUserListString:%s atUserList:%d", this.f12148a, this.f12149b, this.f12150c, numValueOf);
        for (h65.b bVar : this.f12152e) {
            String str2 = (String) bVar.a(0);
            String str3 = (String) bVar.a(1);
            LinkedHashMap linkedHashMap = com.tencent.mm.ui.k1.f195850d;
            if (linkedHashMap != null) {
                linkedHashMap.put(str2, str3);
            }
        }
        p53.z0 z0VarA = p53.s1.a();
        String str4 = this.f12148a;
        String str5 = this.f12153f;
        ((u5) z0VarA).Ia(str5, str4, nt0.b2.A(str5), 0, 0L, "", this.f12149b);
        if (str != null && !str.isEmpty()) {
            ((u5) p53.s1.a()).Fa(str5, str, nt0.b2.A(str5), 0);
        }
        int i18 = SelectConversationUI.f197614v2;
        selectConversationUI.S7(-1, intent);
        selectConversationUI.finish();
    }
}
