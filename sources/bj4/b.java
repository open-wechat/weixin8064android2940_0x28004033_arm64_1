package bj4;

import android.content.Context;
import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.mmdata.rpt.SimilarEmoticonSearchLongpressStruct;
import com.tencent.mm.feature.emoji.api.j6;
import com.tencent.mm.feature.emoji.api.v5;
import com.tencent.mm.feature.emoji.api.x5;
import com.tencent.mm.feature.emoji.api.y5;
import com.tencent.mm.feature.emoji.k0;
import com.tencent.mm.feature.emoji.o0;
import com.tencent.mm.feature.emoji.s0;
import com.tencent.mm.feature.emoji.z1;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.search.data.SimilarEmojiQueryModel;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.vfs.w6;
import kotlin.jvm.internal.o;
import mh4.e3;
import nt0.w1;
import ru1.m;
import tw4.t4;

/* loaded from: classes10.dex */
public final class b implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f16525d;

    /* renamed from: e, reason: collision with root package name */
    public final dq.g f16526e;

    /* renamed from: f, reason: collision with root package name */
    public final d f16527f;

    /* renamed from: g, reason: collision with root package name */
    public final int f16528g;

    public b(Context context, dq.g gVar, d data, int i16) {
        o.g(context, "context");
        o.g(data, "data");
        this.f16525d = context;
        this.f16526e = gVar;
        this.f16527f = data;
        this.f16528g = i16;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        dq.g gVar;
        String md52;
        String str;
        String md53;
        String str2;
        if (menuItem == null || menuItem.getItemId() != 0 || (gVar = this.f16526e) == null) {
            return;
        }
        IEmojiInfo iEmojiInfo = gVar.f215331b;
        String md54 = iEmojiInfo.getMd5();
        String str3 = "";
        if (md54 == null) {
            md54 = "";
        }
        String strJ1 = iEmojiInfo.j1();
        if (strJ1 == null) {
            strJ1 = "";
        }
        String strM = iEmojiInfo.M();
        if (strM == null) {
            strM = "";
        }
        String strQ = iEmojiInfo.Q();
        if (strQ == null) {
            strQ = "";
        }
        SimilarEmoticonSearchLongpressStruct similarEmoticonSearchLongpressStruct = new SimilarEmoticonSearchLongpressStruct();
        d dVar = this.f16527f;
        similarEmoticonSearchLongpressStruct.f57494f = dVar.c() ? 59L : 78L;
        similarEmoticonSearchLongpressStruct.f57492d = similarEmoticonSearchLongpressStruct.b("SessionId", dVar.f16534h, true);
        similarEmoticonSearchLongpressStruct.f57493e = similarEmoticonSearchLongpressStruct.b("SearchId", dVar.f16535i, true);
        if (iEmojiInfo == null || (md52 = iEmojiInfo.getMd5()) == null) {
            md52 = "";
        }
        similarEmoticonSearchLongpressStruct.f57495g = similarEmoticonSearchLongpressStruct.b("ClickMD5", md52, true);
        SimilarEmojiQueryModel similarEmojiQueryModel = dVar.f16531e;
        if (similarEmojiQueryModel == null || (str = similarEmojiQueryModel.f182667e) == null) {
            str = "";
        }
        similarEmoticonSearchLongpressStruct.f57496h = similarEmoticonSearchLongpressStruct.b("QueryMD5", str, true);
        similarEmoticonSearchLongpressStruct.f57497i = dVar.f16532f;
        long j16 = this.f16528g;
        similarEmoticonSearchLongpressStruct.f57498j = j16;
        similarEmoticonSearchLongpressStruct.f57499k = System.currentTimeMillis();
        similarEmoticonSearchLongpressStruct.f57500l = similarEmoticonSearchLongpressStruct.b("RequestId", dVar.f16535i, true);
        similarEmoticonSearchLongpressStruct.f57501m = 2L;
        similarEmoticonSearchLongpressStruct.k();
        e3.m(similarEmoticonSearchLongpressStruct);
        IEmojiInfo iEmojiInfoFa = ((k0) ((v5) n0.c(v5.class))).fa(md54);
        x5 x5Var = (x5) n0.c(x5.class);
        ((z1) ((j6) n0.c(j6.class))).getClass();
        String strG = m.g();
        ((o0) x5Var).getClass();
        String strP = EmojiLogic.p(strG, "", md54);
        if (iEmojiInfoFa == null) {
            int i17 = y1.c(strP) ? 2 : 1;
            ((k0) ((v5) n0.c(v5.class))).getClass();
            EmojiInfo emojiInfo = new EmojiInfo();
            emojiInfo.field_md5 = md54;
            emojiInfo.field_catalog = 65;
            emojiInfo.field_type = i17;
            emojiInfo.field_size = (int) w6.l(strP);
            emojiInfo.field_temp = 1;
            emojiInfo.field_designerID = strJ1;
            emojiInfo.field_thumbUrl = strM;
            emojiInfo.field_activityid = strQ;
            ((k0) ((v5) n0.c(v5.class))).aa(emojiInfo);
            iEmojiInfoFa = emojiInfo;
        }
        m2.j("MicroMsg.WebSearch.SosSimilarUI", "doAddAction %b", Boolean.valueOf(((s0) ((y5) n0.c(y5.class))).aa(this.f16525d, iEmojiInfoFa, 18, w1.s())));
        SimilarEmoticonSearchLongpressStruct similarEmoticonSearchLongpressStruct2 = new SimilarEmoticonSearchLongpressStruct();
        similarEmoticonSearchLongpressStruct2.f57494f = dVar.c() ? 59L : 78L;
        similarEmoticonSearchLongpressStruct2.f57492d = similarEmoticonSearchLongpressStruct2.b("SessionId", dVar.f16535i, true);
        similarEmoticonSearchLongpressStruct2.f57493e = similarEmoticonSearchLongpressStruct2.b("SearchId", dVar.f16535i, true);
        if (iEmojiInfo == null || (md53 = iEmojiInfo.getMd5()) == null) {
            md53 = "";
        }
        similarEmoticonSearchLongpressStruct2.f57495g = similarEmoticonSearchLongpressStruct2.b("ClickMD5", md53, true);
        SimilarEmojiQueryModel similarEmojiQueryModel2 = dVar.f16531e;
        if (similarEmojiQueryModel2 != null && (str2 = similarEmojiQueryModel2.f182667e) != null) {
            str3 = str2;
        }
        similarEmoticonSearchLongpressStruct2.f57496h = similarEmoticonSearchLongpressStruct2.b("QueryMD5", str3, true);
        similarEmoticonSearchLongpressStruct2.f57497i = dVar.f16532f;
        similarEmoticonSearchLongpressStruct2.f57498j = j16;
        similarEmoticonSearchLongpressStruct2.f57499k = System.currentTimeMillis();
        similarEmoticonSearchLongpressStruct2.f57500l = similarEmoticonSearchLongpressStruct2.b("RequestId", dVar.f16535i, true);
        similarEmoticonSearchLongpressStruct2.f57501m = 3L;
        similarEmoticonSearchLongpressStruct2.k();
        e3.m(similarEmoticonSearchLongpressStruct2);
    }
}
