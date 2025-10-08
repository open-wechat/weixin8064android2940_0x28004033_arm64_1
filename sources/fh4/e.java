package fh4;

import bv4.n0;
import com.tencent.mm.autogen.events.WearDownloadEmojiEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.smiley.k0;
import com.tencent.mm.smiley.p0;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.vfs.e8;
import dl.i20;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.lv6;
import wq4.mv6;
import wq4.nv6;

/* loaded from: classes10.dex */
public class e extends b {
    @Override // fh4.b
    public List a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(11001);
        arrayList.add(11004);
        return arrayList;
    }

    @Override // fh4.b
    public byte[] b(int i16, byte[] bArr) throws Throwable {
        InputStream inputStreamOpen;
        InputStream inputStream = null;
        byte[] bArrB = null;
        if (i16 == 11001) {
            lv6 lv6Var = new lv6();
            try {
                lv6Var.parseFrom(bArr);
            } catch (IOException unused) {
            }
            com.tencent.mm.smiley.g.b().getClass();
            boolean z16 = p0.f182848d;
            if (k0.f182819a.f() > lv6Var.f404467d) {
                try {
                    inputStreamOpen = a3.f181960a.getAssets().open("color_emoji");
                } catch (IOException e16) {
                    e = e16;
                    inputStreamOpen = null;
                } catch (Throwable th6) {
                    th = th6;
                    e8.c(inputStream);
                    throw th;
                }
                try {
                    try {
                        bArrB = rj.f.b(inputStreamOpen);
                    } catch (Throwable th7) {
                        th = th7;
                        inputStream = inputStreamOpen;
                        e8.c(inputStream);
                        throw th;
                    }
                } catch (IOException e17) {
                    e = e17;
                    m2.n("MicroMsg.Wear.EmojiServer", e, "", new Object[0]);
                    e8.c(inputStreamOpen);
                    return bArrB;
                }
                e8.c(inputStreamOpen);
                return bArrB;
            }
        } else if (i16 == 11004) {
            dh4.a.a(9);
            mv6 mv6Var = new mv6();
            try {
                mv6Var.parseFrom(bArr);
            } catch (IOException unused2) {
            }
            nv6 nv6Var = new nv6();
            uo4.a aVarAa = ((gz.g) ((qt1.s) n0.c(qt1.s.class))).aa();
            LinkedList linkedList = nv6Var.f406070d;
            if (aVarAa != null) {
                for (EmojiInfo emojiInfo : ((cu1.h) ((gz.g) ((qt1.s) n0.c(qt1.s.class))).aa()).O(mv6Var.f405224d)) {
                    if (!x8.K0(emojiInfo.getMd5())) {
                        linkedList.add(emojiInfo.getMd5());
                    }
                }
            }
            if (linkedList.size() == 0) {
                WearDownloadEmojiEvent wearDownloadEmojiEvent = new WearDownloadEmojiEvent();
                String[] strArr = {mv6Var.f405224d};
                i20 i20Var = wearDownloadEmojiEvent.f52323g;
                i20Var.f213123b = strArr;
                i20Var.f213122a = 1;
                wearDownloadEmojiEvent.e();
            }
            try {
                return nv6Var.toByteArray();
            } catch (IOException unused3) {
            }
        }
        return null;
    }
}
