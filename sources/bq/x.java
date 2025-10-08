package bq;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes10.dex */
public final class x implements kq.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f17355a;

    public x(y yVar) {
        this.f17355a = yVar;
    }

    @Override // kq.i
    public final void onResult(int i16, String str) {
        y yVar = this.f17355a;
        if (i16 == 0) {
            yVar.getClass();
            m2.j("MicroMsg.EmojiUploadLogic", "deal success " + str, null);
            uo4.a aVar = yVar.f17358c;
            if (str != null && !kotlin.jvm.internal.o.b(str, yVar.f17356a.getMd5())) {
                EmojiInfo emojiInfoN = ((cu1.h) aVar).N(str);
                kotlin.jvm.internal.o.f(emojiInfoN, "getEmojiByMd5(...)");
                yVar.f17356a = emojiInfoN;
            }
            EmojiInfo emojiInfo = yVar.f17356a;
            ((cu1.h) aVar).getClass();
            rp.a.f().d(emojiInfo, false);
            ((gz.g) ((qt1.s) n0.c(qt1.s.class))).fa().i(yVar.f17356a);
            w wVar = yVar.f17357b;
            if (wVar != null) {
                ((kq.f) wVar).a(0, str, yVar.f17356a.field_activityid);
                return;
            }
            return;
        }
        if (i16 != 2 && i16 != 11) {
            switch (i16) {
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    EmojiInfo emojiInfo2 = yVar.f17356a;
                    int i17 = emojiInfo2.field_captureUploadCounter;
                    if (i17 >= 5) {
                        i16 = 9;
                        break;
                    } else {
                        emojiInfo2.field_captureUploadCounter = i17 + 1;
                        ((cu1.h) ((gz.g) ((qt1.s) n0.c(qt1.s.class))).aa()).m(yVar.f17356a);
                        if (i16 != 1) {
                            i16 = 0;
                            break;
                        } else {
                            i16 = 1;
                            break;
                        }
                    }
            }
        }
        w wVar2 = yVar.f17357b;
        if (wVar2 != null) {
            ((kq.f) wVar2).a(i16, null, null);
        }
    }
}
