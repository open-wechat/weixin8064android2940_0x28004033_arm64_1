package qp;

import android.database.Cursor;
import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r4;
import java.util.LinkedList;
import wq4.f95;

/* loaded from: classes4.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338616d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(EmojiDebugUI emojiDebugUI) {
        super(0);
        this.f338616d = emojiDebugUI;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append("version: " + eq.j.f223055c + '\n');
        sb6.append("type: " + eq.j.f223054b + '\n');
        StringBuilder sb7 = new StringBuilder("size: ");
        LinkedList linkedList = eq.j.f223056d;
        synchronized (linkedList) {
        }
        sb7.append(linkedList.size());
        sb7.append('\n');
        sb6.append(sb7.toString());
        StringBuilder sb8 = new StringBuilder("updateTime: ");
        int i16 = 0;
        bq.v.f17352a.a(false);
        sb8.append(x8.v(r3.c().getInt("word_list_update_time", 0)));
        sb8.append('\n');
        sb6.append(sb8.toString());
        synchronized (linkedList) {
        }
        sb6.append(ph5.n0.e0(linkedList, "\n", null, null, 0, null, null, 62, null));
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(this.f338616d);
        r1Var.g(sb6.toString());
        r1Var.a(true);
        r1Var.o();
        Cursor cursorA = r4.f().f183751p.f376141d.a("select * from EmojiSuggestCacheInfo", null, 2);
        String str = uu4.n.f376140g;
        if (cursorA != null) {
            while (cursorA.moveToNext()) {
                eq.e eVar = new eq.e();
                eVar.convertFrom(cursorA);
                f95 f95Var = new f95();
                byte[] bArr = eVar.field_content;
                if (bArr != null) {
                    try {
                        f95Var.parseFrom(bArr);
                    } catch (Exception e16) {
                        m2.m("safeParser", "", e16);
                    }
                }
                StringBuilder sb9 = new StringBuilder("dump: ");
                sb9.append(i16);
                sb9.append(": ");
                sb9.append(eVar.field_desc);
                sb9.append(", ");
                sb9.append(eVar.field_updateTime);
                sb9.append("; ");
                LinkedList Emoji = f95Var.f398890d;
                kotlin.jvm.internal.o.f(Emoji, "Emoji");
                sb9.append(ph5.n0.e0(Emoji, null, null, null, 0, null, uu4.m.f376138d, 31, null));
                m2.j(str, sb9.toString(), null);
                i16++;
            }
            cursorA.close();
        }
        m2.j(str, "dump done: count " + i16, null);
        return oh5.f0.f319900a;
    }
}
