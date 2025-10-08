package kq;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.List;
import wq4.th6;
import wq4.zf0;

/* loaded from: classes10.dex */
public class q extends k {

    /* renamed from: g */
    public int f293533g;

    /* renamed from: h */
    public String f293534h;

    public q(EmojiInfo emojiInfo, boolean z16, i iVar) {
        this(emojiInfo, z16, null, 0, null, null, null, iVar);
    }

    public q(EmojiInfo emojiInfo, boolean z16, List list, int i16, th6 th6Var, zf0 zf0Var, List list2, i iVar) {
        super(emojiInfo, z16, iVar);
        this.f293533g = 0;
        m2.j("MicroMsg.EmojiUploadCDN", "prepare: %s", emojiInfo.field_md5);
        new bq.h(emojiInfo, z16, list, i16, th6Var, zf0Var, list2).j().K(new o(this, th6Var));
    }
}
