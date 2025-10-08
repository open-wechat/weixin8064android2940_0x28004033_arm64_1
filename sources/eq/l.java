package eq;

import bq.v;
import com.tencent.mm.autogen.mmdata.rpt.SuggestEmoiconWordListStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r4;
import java.util.LinkedList;
import uu4.w;
import uu4.x;
import wq4.z53;

/* loaded from: classes4.dex */
public final class l implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SuggestEmoiconWordListStruct f223058a;

    public l(SuggestEmoiconWordListStruct suggestEmoiconWordListStruct) {
        this.f223058a = suggestEmoiconWordListStruct;
    }

    @Override // a65.a
    public Object call(Object obj) {
        LinkedList linkedList;
        LinkedList linkedList2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        z53 z53Var = (z53) fVar.f66523d;
        StringBuilder sb6 = new StringBuilder("updateWordList: ");
        sb6.append(i16);
        sb6.append(", ");
        sb6.append(i17);
        sb6.append("; ");
        sb6.append((z53Var == null || (linkedList2 = z53Var.f415751d) == null) ? null : Integer.valueOf(linkedList2.size()));
        m2.j("MicroMsg.EmojiSuggestCache", sb6.toString(), null);
        m.f223059a = false;
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        SuggestEmoiconWordListStruct suggestEmoiconWordListStruct = this.f223058a;
        suggestEmoiconWordListStruct.f58094e = jCurrentTimeMillis;
        if (i16 == 0 && i17 == 0) {
            suggestEmoiconWordListStruct.f58095f = 1L;
            suggestEmoiconWordListStruct.f58096g = (z53Var == null || (linkedList = z53Var.f415751d) == null) ? 0 : linkedList.size();
            suggestEmoiconWordListStruct.f58097h = suggestEmoiconWordListStruct.b("WordVersion", String.valueOf(z53Var != null ? z53Var.f415753f : 0L), true);
            if (z53Var != null && z53Var.f415751d.size() > 0) {
                v vVar = v.f17352a;
                int iI1 = (int) x8.i1();
                vVar.a(false);
                vVar.c().putInt("word_list_update_time", iI1);
                byte[] byteArray = z53Var.toByteArray();
                x xVarE = r4.f().e();
                xVarE.getClass();
                xVarE.replace(new w("cache_type_words_list", byteArray));
                j.f223053a.c();
            }
        } else {
            suggestEmoiconWordListStruct.f58095f = 2L;
        }
        return Boolean.valueOf(suggestEmoiconWordListStruct.k());
    }
}
