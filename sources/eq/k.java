package eq;

import bq.v;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.SuggestEmoiconWordListStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.d0;
import iw1.e0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final k f223057d = new k();

    public k() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_emoji_suggest_personal_words_interval, 0);
        v vVar = v.f17352a;
        vVar.a(false);
        int i16 = vVar.c().getInt("word_list_update_time", 0);
        m2.j("MicroMsg.EmojiSuggestCache", "checkWordListUpdate: config " + iSa + ", last " + i16 + ", running " + m.f223059a, null);
        if (iSa > 0 && x8.H1(i16) >= iSa * 3600 && !m.f223059a) {
            m.f223059a = true;
            SuggestEmoiconWordListStruct suggestEmoiconWordListStruct = new SuggestEmoiconWordListStruct();
            suggestEmoiconWordListStruct.f58093d = System.currentTimeMillis();
            new bq.d().j().K(new l(suggestEmoiconWordListStruct));
        }
        return f0.f319900a;
    }
}
