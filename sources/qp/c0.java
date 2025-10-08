package qp;

import android.database.Cursor;
import com.tencent.mm.R;
import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338592d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(EmojiDebugUI emojiDebugUI) {
        super(0);
        this.f338592d = emojiDebugUI;
    }

    @Override // di5.a
    public Object invoke() {
        ArrayList arrayList = new ArrayList();
        Cursor all = r4.f().c().getAll();
        if (all != null) {
            while (all.moveToNext()) {
                EmojiInfo emojiInfo = new EmojiInfo();
                emojiInfo.convertFrom(all);
                arrayList.add(emojiInfo);
            }
            all.close();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (ru1.m.o((EmojiInfo) next)) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it5 = arrayList.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                Object next2 = it5.next();
                EmojiInfo emojiInfo2 = (EmojiInfo) next2;
                if ((ru1.m.o(emojiInfo2) || ru1.m.k(emojiInfo2)) ? false : true) {
                    arrayList3.add(next2);
                }
            }
            EmojiDebugUI emojiDebugUI = this.f338592d;
            m2.j(emojiDebugUI.e, "add emoji, " + arrayList.size(), null);
            StringBuilder sb6 = new StringBuilder("add emoji, custom ");
            ArrayList arrayList4 = new ArrayList();
            Iterator it6 = arrayList.iterator();
            while (it6.hasNext()) {
                Object next3 = it6.next();
                int i16 = ((EmojiInfo) next3).field_catalog;
                ht4.e0 e0Var = EmojiInfo.f183366z2;
                if (i16 == 81) {
                    arrayList4.add(next3);
                }
            }
            sb6.append(arrayList4.size());
            sb6.append(' ');
            String string = sb6.toString();
            String str = emojiDebugUI.e;
            m2.j(str, string, null);
            StringBuilder sb7 = new StringBuilder("add emoji, non store custom ");
            ArrayList arrayList5 = new ArrayList();
            Iterator it7 = arrayList.iterator();
            while (it7.hasNext()) {
                Object next4 = it7.next();
                EmojiInfo emojiInfo3 = (EmojiInfo) next4;
                if ((ru1.m.o(emojiInfo3) || ru1.m.k(emojiInfo3)) ? false : true) {
                    arrayList5.add(next4);
                }
            }
            sb7.append(arrayList5.size());
            m2.j(str, sb7.toString(), null);
            ArrayList arrayList6 = new ArrayList();
            Iterator it8 = arrayList.iterator();
            while (it8.hasNext()) {
                Object next5 = it8.next();
                EmojiInfo emojiInfo4 = (EmojiInfo) next5;
                if ((ru1.m.o(emojiInfo4) || ru1.m.k(emojiInfo4) || !(x8.K0(emojiInfo4.field_cdnUrl) ^ true)) ? false : true) {
                    arrayList6.add(next5);
                }
            }
            ArrayList arrayList7 = new ArrayList();
            Iterator it9 = arrayList6.iterator();
            while (it9.hasNext()) {
                arrayList7.add(((EmojiInfo) it9.next()).getMd5());
            }
            Collections.shuffle(arrayList7);
            kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
            ah0.v.K("EmojiDebugUI_addEmoji", true, new n(arrayList7, emojiDebugUI, new kotlin.jvm.internal.c0(), c0Var, new Object(), new kotlin.jvm.internal.f0(), r3.g(emojiDebugUI, emojiDebugUI.getString(R.string.c0d), true, 0, new q(c0Var))));
        }
        return oh5.f0.f319900a;
    }
}
