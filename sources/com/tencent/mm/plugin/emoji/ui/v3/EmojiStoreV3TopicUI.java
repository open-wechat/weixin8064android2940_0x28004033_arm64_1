package com.tencent.mm.plugin.emoji.ui.v3;

import android.os.Bundle;
import com.tencent.mm.autogen.mmdata.rpt.EmoticonStoreActionStruct;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.plugin.emoji.model.v;
import com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import du1.t;
import java.util.LinkedList;
import kotlin.Metadata;
import nu1.a;
import nu1.j;
import ot1.m;
import pt1.b;
import pt1.i;
import wq4.gg0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/emoji/ui/v3/EmojiStoreV3TopicUI;", "Lcom/tencent/mm/plugin/emoji/ui/BaseEmojiStoreUI;", "<init>", "()V", "plugin-emoji_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EmojiStoreV3TopicUI extends BaseEmojiStoreUI {
    public byte[] L;
    public String M;

    /* renamed from: J, reason: collision with root package name */
    public final String f92964J = "MicroMsg.EmojiStoreV3TopicUI";
    public String K = "";
    public int N = -1;

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    /* renamed from: P6, reason: from getter */
    public int getN() {
        return this.N;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public EmoticonStoreActionStruct Q6(int i16, j jVar) {
        gg0 gg0Var;
        String str = this.f92964J;
        EmoticonStoreActionStruct emoticonStoreActionStructB = EmojiLogic.b();
        emoticonStoreActionStructB.f53305e = 4;
        emoticonStoreActionStructB.f53310j = this.N;
        emoticonStoreActionStructB.f53304d = a.f314726a;
        emoticonStoreActionStructB.f53306f = i16;
        if (i16 == 1) {
            try {
                int firstVisiblePosition = this.f92277m.getFirstVisiblePosition();
                int lastVisiblePosition = this.f92277m.getLastVisiblePosition();
                if (lastVisiblePosition - firstVisiblePosition <= 0) {
                    m2.j(str, "getEmoticonStoreActionStruct failed, start:" + firstVisiblePosition + ", end:" + lastVisiblePosition, null);
                    return emoticonStoreActionStructB;
                }
                LinkedList linkedList = new LinkedList();
                while (firstVisiblePosition < lastVisiblePosition) {
                    i item = this.f92278n.getItem(firstVisiblePosition);
                    if (item != null && (gg0Var = item.f330603b) != null) {
                        linkedList.add(new j(firstVisiblePosition + 1, gg0Var.f399873f, gg0Var, item.f330612k));
                    }
                    firstVisiblePosition++;
                }
                j.f314734e.a(emoticonStoreActionStructB, linkedList);
            } catch (Exception e16) {
                m2.n(str, e16, "", new Object[0]);
            }
        } else if ((i16 == 2 || i16 == 3 || i16 == 4) && jVar != null) {
            gg0 gg0Var2 = jVar.f314737c;
            emoticonStoreActionStructB.u(gg0Var2 != null ? gg0Var2.f399871d : null);
            emoticonStoreActionStructB.p(String.valueOf(jVar.f314735a));
            emoticonStoreActionStructB.q(jVar.f314736b);
            emoticonStoreActionStructB.r(String.valueOf(EmojiLogic.l(gg0Var2 != null ? gg0Var2.D : null)));
            emoticonStoreActionStructB.t(String.valueOf(EmojiLogic.n(gg0Var2 != null ? gg0Var2.D : null)));
            emoticonStoreActionStructB.s(EmojiLogic.m(gg0Var2 != null ? gg0Var2.D : null));
            String str2 = jVar.f314738d;
            emoticonStoreActionStructB.v(str2 != null ? str2 : "");
        }
        return emoticonStoreActionStructB;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    /* renamed from: R6, reason: from getter */
    public byte[] getL() {
        return this.L;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public int T6() {
        String str = this.M;
        return str == null || str.length() == 0 ? 13 : 14;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public int U6() {
        return 5;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public void Y6(v vVar, boolean z16, boolean z17) {
        super.Y6(vVar, z16, z17);
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public boolean a7() {
        return false;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public b c7() {
        return new m(getContext());
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public void d7(int i16, j jVar) {
        Q6(i16, jVar).k();
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI
    public void e7(t tVar) {
        if (tVar != null) {
            tVar.f216145m = this.M;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI, com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        setMMTitle(this.K);
        super.initView();
        showOptionMenu(0, false);
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI, com.tencent.mm.plugin.emoji.ui.EmojiBaseActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String stringExtra = getIntent().getStringExtra("topic_name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.K = stringExtra;
        getIntent().getIntExtra("topic_id", -1);
        getIntent().getStringExtra("topic_ad_url");
        getIntent().getStringExtra("topic_icon_url");
        getIntent().getStringExtra("topic_desc");
        this.L = getIntent().getByteArrayExtra("emotion_list_buf");
        this.M = getIntent().getStringExtra("extra_ip_set_key");
        this.N = getIntent().getIntExtra("entrance_scene", 11);
        super.onCreate(bundle);
        g0.INSTANCE.c(12740, 3, "", "", 0, Integer.valueOf(this.N), 11);
    }

    @Override // com.tencent.mm.plugin.emoji.ui.BaseEmojiStoreUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
