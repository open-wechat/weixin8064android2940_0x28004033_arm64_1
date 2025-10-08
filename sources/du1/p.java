package du1;

import android.content.SharedPreferences;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.autogen.events.RePullEmojiInfoDescEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r4;
import ht4.i0;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.cv3;
import wq4.o53;
import wq4.p53;
import wq4.vf0;

/* loaded from: classes9.dex */
public class p extends n1 implements l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f216123d;

    /* renamed from: e */
    public u0 f216124e;

    /* renamed from: f */
    public String f216125f;

    /* renamed from: g */
    public final eu1.d f216126g;

    /* renamed from: h */
    public final boolean f216127h;

    /* renamed from: i */
    public final RePullEmojiInfoDescEvent f216128i;

    public p(String str) {
        this.f216125f = "";
        this.f216127h = false;
        this.f216128i = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new o53();
        lVar.f66575b = new p53();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getemotiondesc";
        lVar.f66577d = 521;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f216123d = lVar.a();
        this.f216125f = str;
        this.f216128i = new RePullEmojiInfoDescEvent();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        String str = this.f216125f;
        this.f216124e = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f216123d;
        ((o53) oVar.f66620a.f66594a).f406306d = str;
        if (!TextUtils.isEmpty(str)) {
            return dispatch(sVar, oVar, this);
        }
        m2.s("MicroMsg.emoji.NetSceneGetEmotionDesc", "get emoji desc faild. product id is null.", null);
        return -1;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 521;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        long jB;
        boolean z16 = this.f216127h;
        xu4.a0 a0Var = null;
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.modelbase.o oVar = this.f216123d;
            if (!z16) {
                LinkedList linkedList = ((p53) oVar.f66621b.f66604a).f407099e;
                ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
                uu4.k kVarA = r4.f().a();
                String str2 = this.f216125f;
                int i19 = ((p53) oVar.f66621b.f66604a).f407100f;
                int i26 = ((p53) oVar.f66621b.f66604a).f407102h;
                SharedPreferences sharedPreferences = kVarA.f376135e;
                if (sharedPreferences != null) {
                    sharedPreferences.edit().putLong("274544" + str2, System.currentTimeMillis()).commit();
                }
                if (linkedList != null && linkedList.size() > 0) {
                    i0 i0Var = kVarA.f376134d;
                    if (i0Var instanceof xu4.a0) {
                        a0Var = (xu4.a0) i0Var;
                        jB = a0Var.b(Thread.currentThread().getId());
                    } else {
                        jB = -1;
                    }
                    i0Var.delete("EmojiInfoDesc", "groupId=?", new String[]{str2});
                    uu4.j jVar = new uu4.j();
                    jVar.field_groupId = str2;
                    jVar.field_click_flag = i19;
                    jVar.field_download_flag = i26;
                    Iterator it = linkedList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            vf0 vf0Var = (vf0) it.next();
                            jVar.field_md5 = vf0Var.f412463d;
                            Iterator it5 = vf0Var.f412465f.iterator();
                            while (it5.hasNext()) {
                                cv3 cv3Var = (cv3) it5.next();
                                jVar.field_desc = cv3Var.f396827e;
                                jVar.field_lang = cv3Var.f396826d;
                                jVar.field_md5_lang = jVar.field_md5 + jVar.field_lang;
                                if (i0Var.d("EmojiInfoDesc", "md5_lang", jVar.convertTo()) < 0) {
                                    if (a0Var != null) {
                                        a0Var.h(jB);
                                    }
                                }
                            }
                        } else {
                            i0Var.d("EmojiInfoDesc", "md5_lang", jVar.convertTo());
                            if (a0Var != null) {
                                a0Var.h(jB);
                            }
                        }
                    }
                }
                if (linkedList != null && linkedList.size() > 0) {
                    m2.j("MicroMsg.emoji.NetSceneGetEmotionDesc", "end getEmojiDesc, productId: %s ", this.f216125f);
                    RePullEmojiInfoDescEvent rePullEmojiInfoDescEvent = this.f216128i;
                    rePullEmojiInfoDescEvent.f51993g.f213781a = this.f216125f;
                    rePullEmojiInfoDescEvent.e();
                }
            } else if ((((p53) oVar.f66621b.f66604a).f407102h & 1) == 1) {
                eu1.e.b(this.f216126g);
            } else {
                m2.j("MicroMsg.emoji.NetSceneGetEmotionDesc", "new emotion is can't download. ignore", null);
            }
        } else {
            m2.j("MicroMsg.emoji.NetSceneGetEmotionDesc", "end getEmojiDesc, & errType:%d, errCode:%d, productId: %s ", Integer.valueOf(i17), Integer.valueOf(i18), this.f216125f);
            if (z16) {
                m2.j("MicroMsg.emoji.NetSceneGetEmotionDesc", "new emotion get des failed. ignore", null);
            }
        }
        this.f216124e.onSceneEnd(i17, i18, str, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 50;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        return p1.EOk;
    }

    public p(String str, eu1.d dVar) {
        this.f216125f = "";
        this.f216127h = false;
        this.f216128i = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new o53();
        lVar.f66575b = new p53();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getemotiondesc";
        lVar.f66577d = 521;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f216123d = lVar.a();
        this.f216125f = str;
        this.f216126g = dVar;
        this.f216127h = true;
        this.f216128i = new RePullEmojiInfoDescEvent();
    }
}
