package rn0;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import java.util.Map;
import pb0.s3;

/* loaded from: classes7.dex */
public class d extends h {

    /* renamed from: b, reason: collision with root package name */
    public EmojiInfo f347244b;

    /* renamed from: c, reason: collision with root package name */
    public int f347245c = 0;

    @Override // rn0.h
    public h a() {
        return new d();
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, q qVar, String str, dm.g gVar, int i16, int i17) {
        if (qVar.f347435i == 2001) {
            qb0.g0 g0Var = (qb0.g0) bv4.n0.c(qb0.g0.class);
            EmojiInfo emojiInfo = this.f347244b;
            if (emojiInfo == null) {
                emojiInfo = new EmojiInfo();
            }
            int i18 = this.f347245c;
            ((s3) g0Var).getClass();
            i13.l.a(sb6, emojiInfo, i18);
        }
    }

    @Override // rn0.h
    public void d(Map map, q qVar) {
        if (qVar.f347435i == 2001) {
            EmojiInfo emojiInfo = new EmojiInfo();
            String str = (String) map.get(".msg.appmsg.emoji.md5");
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            emojiInfo.field_md5 = str;
            emojiInfo.field_type = x8.O((String) map.get(".msg.appmsg.emoji.type"), 0);
            emojiInfo.field_width = x8.O((String) map.get(".msg.appmsg.emoji.width"), 0);
            emojiInfo.field_height = x8.O((String) map.get(".msg.appmsg.emoji.height"), 0);
            emojiInfo.field_size = x8.O((String) map.get(".msg.appmsg.emoji.len"), 0);
            String str2 = (String) map.get(".msg.appmsg.emoji.aeskey");
            if (str2 == null) {
                str2 = "";
            }
            emojiInfo.field_aeskey = str2;
            String str3 = (String) map.get(".msg.appmsg.emoji.cdnurl");
            if (str3 == null) {
                str3 = "";
            }
            emojiInfo.field_cdnUrl = str3;
            String str4 = (String) map.get(".msg.appmsg.emoji.encrypturl");
            if (str4 == null) {
                str4 = "";
            }
            emojiInfo.field_encrypturl = str4;
            String str5 = (String) map.get(".msg.appmsg.emoji.externurl");
            if (str5 == null) {
                str5 = "";
            }
            emojiInfo.field_externUrl = str5;
            String str6 = (String) map.get(".msg.appmsg.emoji.externmd5");
            if (str6 == null) {
                str6 = "";
            }
            emojiInfo.field_externMd5 = str6;
            String str7 = (String) map.get(".msg.appmsg.emoji.productid");
            if (str7 == null) {
                str7 = "";
            }
            emojiInfo.field_groupId = str7;
            String str8 = (String) map.get(".msg.appmsg.emoji.designerid");
            if (str8 == null) {
                str8 = "";
            }
            emojiInfo.field_designerID = str8;
            String str9 = (String) map.get(".msg.appmsg.emoji.attachedtext");
            emojiInfo.field_attachedText = str9 != null ? str9 : "";
            emojiInfo.field_temp = 1;
            emojiInfo.field_catalog = 65;
            emojiInfo.field_state = 8;
            this.f347244b = emojiInfo;
            this.f347245c = x8.O((String) map.get(".msg.appmsg.emoji.localreceivestatus"), 0);
            if (map.get(".msg.appmsg.emoji.localreceivestatus") == null && map.get(".msg.appmsg.wcpayinfo.receivestatus") != null) {
                this.f347245c = x8.O((String) map.get(".msg.appmsg.wcpayinfo.receivestatus"), 0);
            }
            ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            if (r4.f().c().X1(emojiInfo.field_md5) == null) {
                ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
                r4.f().c().R0(this.f347244b);
            }
        }
    }
}
