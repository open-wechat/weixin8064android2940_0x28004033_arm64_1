package com.tencent.mm.plugin.emoji.ui.v2;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.EmoticonStoreActionStruct;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.io.IOException;
import java.util.LinkedList;
import wq4.gg0;
import wq4.i15;
import wq4.rf0;

/* loaded from: classes10.dex */
public class EmojiStoreV2RankUI extends BaseEmojiStoreUI {

    /* renamed from: J, reason: collision with root package name */
    public final EmoticonStoreActionStruct f92749J = EmojiLogic.b();
    public boolean K = true;

    public static void k7(EmojiStoreV2RankUI emojiStoreV2RankUI) {
        gg0 gg0Var;
        EmoticonStoreActionStruct emoticonStoreActionStruct = emojiStoreV2RankUI.f92749J;
        try {
            int firstVisiblePosition = emojiStoreV2RankUI.f92277m.getFirstVisiblePosition();
            int lastVisiblePosition = emojiStoreV2RankUI.f92277m.getLastVisiblePosition();
            if (lastVisiblePosition - firstVisiblePosition <= 0) {
                return;
            }
            LinkedList linkedList = new LinkedList();
            while (firstVisiblePosition < lastVisiblePosition) {
                pt1.i item = emojiStoreV2RankUI.f92278n.getItem(firstVisiblePosition);
                if (item != null && (gg0Var = item.f330603b) != null) {
                    linkedList.add(new nu1.j(firstVisiblePosition + 1, gg0Var.f399888x, gg0Var, item.f330612k));
                }
                firstVisiblePosition++;
            }
            emoticonStoreActionStruct.f53306f = 1;
            nu1.j.f314734e.a(emoticonStoreActionStruct, linkedList);
            emoticonStoreActionStruct.k();
        } catch (Exception e16) {
            m2.n("MicroMsg.EmojiStoreV2RankUI", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public void N6(int i16, int i17, String str, du1.t tVar) {
        super.N6(i16, i17, str, tVar);
        if (this.K) {
            x3.i(new m(this), 300L);
            this.K = false;
        }
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public int P6() {
        return 5;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public int T6() {
        return 10;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public int U6() {
        return 105;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public void W6(pt1.i iVar, int i16) {
        if (iVar == null) {
            m2.j("MicroMsg.EmojiStoreV2RankUI", "item is null.", null);
            return;
        }
        boolean zG = this.f92278n.g(i16);
        if (iVar.f330602a == pt1.h.cellset) {
            rf0 rf0Var = iVar.f330605d;
            if (rf0Var == null) {
                m2.j("MicroMsg.EmojiStoreV2RankUI", "banner set is null. do nothing", null);
                return;
            } else {
                cu1.m.a(getContext(), rf0Var, false);
                return;
            }
        }
        gg0 gg0Var = iVar.f330603b;
        if (gg0Var == null) {
            m2.j("MicroMsg.EmojiStoreV2RankUI", "summary is null. do nothing", null);
            return;
        }
        String strValueOf = String.valueOf(i16 + 1);
        EmoticonStoreActionStruct emoticonStoreActionStruct = this.f92749J;
        emoticonStoreActionStruct.p(strValueOf);
        emoticonStoreActionStruct.u(gg0Var.f399871d);
        emoticonStoreActionStruct.q(gg0Var.f399888x);
        emoticonStoreActionStruct.f53306f = 3;
        emoticonStoreActionStruct.r(String.valueOf(EmojiLogic.l(gg0Var.D)));
        emoticonStoreActionStruct.t(String.valueOf(EmojiLogic.n(gg0Var.D)));
        emoticonStoreActionStruct.s(EmojiLogic.m(gg0Var.D));
        emoticonStoreActionStruct.k();
        cu1.m.c(getContext(), gg0Var, false, 5, iVar.f330607f, iVar.f330606e, getIntent().getStringExtra("to_talker_name"), 105, this.f92749J, zG);
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public boolean a7() {
        return false;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public pt1.b c7() {
        return new ot1.m(getContext());
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        setMMTitle(R.string.f47056bz0);
        this.f92277m.setOnScrollListener(new l(this));
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI, com.tencent.mm.plugin.emoji.ui.EmojiBaseActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12740, 4, "", "", "", 2, 5);
        EmoticonStoreActionStruct emoticonStoreActionStruct = this.f92749J;
        emoticonStoreActionStruct.f53305e = 3;
        emoticonStoreActionStruct.f53310j = 2L;
        this.A.f92221k = emoticonStoreActionStruct;
        long jCurrentTimeMillis = System.currentTimeMillis();
        i15 i15Var = new i15();
        i15Var.f401252f = jCurrentTimeMillis;
        emoticonStoreActionStruct.f53304d = jCurrentTimeMillis;
        m2.j("MicroMsg.EmojiStoreV2RankUI", "initeData: %s", Long.valueOf(jCurrentTimeMillis));
        try {
            this.f92286v = i15Var.toByteArray();
        } catch (IOException e16) {
            m2.n("MicroMsg.EmojiStoreV2RankUI", e16, "", new Object[0]);
        }
    }
}
