package nu1;

import com.tencent.mm.autogen.mmdata.rpt.DesignerEmojiStruct;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import wq4.af0;
import wq4.rf0;

/* loaded from: classes10.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static long f314726a = -1;

    public static final String a(com.tencent.mm.plugin.emoji.model.b bVar) {
        if (bVar == null) {
            return "";
        }
        rf0 rf0Var = bVar.f92146a;
        String str = rf0Var != null ? rf0Var.f409011o : null;
        String str2 = str != null ? str : "";
        if (!x8.K0(str2)) {
            return str2;
        }
        if (bVar.f92148c) {
            return x8.K0(rf0Var != null ? rf0Var.f409005f : null) ? "H5" : "Toptic";
        }
        return "null";
    }

    public static final void b(EmojiInfo emojiInfo, int i16, int i17, long j16, int i18) {
        if (emojiInfo == null) {
            return;
        }
        DesignerEmojiStruct designerEmojiStruct = new DesignerEmojiStruct();
        designerEmojiStruct.f53053d = i17;
        designerEmojiStruct.f53054e = i16;
        designerEmojiStruct.f53055f = designerEmojiStruct.b("MD5Key", emojiInfo.field_md5.toString(), true);
        designerEmojiStruct.f53056g = designerEmojiStruct.b("SearchID", String.valueOf(j16), true);
        designerEmojiStruct.f53057h = designerEmojiStruct.b("DesignerId", emojiInfo.field_designerID, true);
        designerEmojiStruct.f53058i = designerEmojiStruct.b("Pid", emojiInfo.field_groupId, true);
        designerEmojiStruct.f53059j = i18;
        designerEmojiStruct.f53060k = designerEmojiStruct.b("sessionid", String.valueOf(f314726a), true);
        designerEmojiStruct.k();
    }

    public static final void c(af0 af0Var, int i16, int i17, long j16, int i18) {
        if (af0Var == null) {
            return;
        }
        DesignerEmojiStruct designerEmojiStruct = new DesignerEmojiStruct();
        designerEmojiStruct.f53053d = i17;
        designerEmojiStruct.f53054e = i16;
        designerEmojiStruct.f53055f = designerEmojiStruct.b("MD5Key", af0Var.f394713d.toString(), true);
        designerEmojiStruct.f53056g = designerEmojiStruct.b("SearchID", String.valueOf(j16), true);
        designerEmojiStruct.f53057h = designerEmojiStruct.b("DesignerId", af0Var.f394716g, true);
        designerEmojiStruct.f53058i = designerEmojiStruct.b("Pid", af0Var.f394719m, true);
        designerEmojiStruct.f53059j = i18;
        designerEmojiStruct.f53060k = designerEmojiStruct.b("sessionid", String.valueOf(f314726a), true);
        designerEmojiStruct.k();
    }
}
