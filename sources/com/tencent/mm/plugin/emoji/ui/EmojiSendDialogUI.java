package com.tencent.mm.plugin.emoji.ui;

import android.content.Intent;
import b45.u5;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import com.tencent.mm.ui.MMBaseActivity;
import com.tencent.mm.vfs.w6;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class EmojiSendDialogUI extends MMBaseActivity {

    /* renamed from: f, reason: collision with root package name */
    public EmojiInfo f92427f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f92428g = false;

    /* renamed from: h, reason: collision with root package name */
    public String f92429h;

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        overridePendingTransition(-1, -1);
        super.finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1001) {
            if (i17 == -1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiSendDialogUI", "select contact result", null);
                String stringExtra = intent.getStringExtra("Select_Conv_User");
                String stringExtra2 = intent.getStringExtra("custom_send_text");
                ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
                EmojiInfo emojiInfoX1 = r4.f().c().X1(this.f92427f.getMd5());
                if (emojiInfoX1 == null) {
                    String strG = ru1.m.g();
                    EmojiInfo emojiInfo = this.f92427f;
                    String strP = EmojiLogic.p(strG, emojiInfo.field_groupId, emojiInfo.getMd5());
                    if (w6.k(strP)) {
                        int i18 = com.tencent.mm.sdk.platformtools.y1.c(strP) ? 2 : 1;
                        EmojiInfo emojiInfo2 = this.f92427f;
                        ht4.e0 e0Var = EmojiInfo.f183366z2;
                        emojiInfo2.field_catalog = 65;
                        emojiInfo2.field_type = i18;
                        emojiInfo2.field_size = (int) w6.l(strP);
                        emojiInfo2.field_temp = 1;
                        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
                        emojiInfoX1 = r4.f().c().S0(emojiInfo2, true);
                    }
                }
                if (stringExtra == null) {
                    stringExtra = "";
                }
                Iterator it = x8.P1(stringExtra.split(",")).iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (emojiInfoX1 != null) {
                        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).ma().Z(str, emojiInfoX1, null, null);
                        if (!x8.K0(stringExtra2)) {
                            ((u5) p53.s1.a()).ma(stringExtra2, str);
                        }
                    }
                }
                setResult(-1);
            } else {
                setResult(0);
            }
            finish();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0084  */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r5) {
        /*
            r4 = this;
            r0 = -1
            r4.overridePendingTransition(r0, r0)
            super.onCreate(r5)
            r5 = 1
            r4.requestWindowFeature(r5)
            android.view.Window r0 = r4.getWindow()
            r1 = 0
            r0.setStatusBarColor(r1)
            android.content.Intent r0 = r4.getIntent()
            java.lang.String r1 = "emoji_info"
            android.os.Parcelable r0 = r0.getParcelableExtra(r1)
            com.tencent.mm.storage.emotion.EmojiInfo r0 = (com.tencent.mm.storage.emotion.EmojiInfo) r0
            r4.f92427f = r0
            android.content.Intent r0 = r4.getIntent()
            java.lang.String r1 = "ad_uxInfo"
            r0.getStringExtra(r1)
            java.lang.Class<qt1.s> r0 = qt1.s.class
            bv4.m r0 = bv4.n0.c(r0)
            qt1.s r0 = (qt1.s) r0
            gz.g r0 = (gz.g) r0
            uo4.b r0 = r0.fa()
            com.tencent.mm.storage.emotion.EmojiInfo r1 = r4.f92427f
            java.lang.String r1 = r1.field_md5
            com.tencent.mm.storage.emotion.EmojiInfo r0 = r0.y(r1)
            if (r0 == 0) goto L46
            r4.f92427f = r0
            r4.f92428g = r5
        L46:
            java.lang.String r5 = ru1.m.g()
            com.tencent.mm.storage.emotion.EmojiInfo r0 = r4.f92427f
            java.lang.String r1 = r0.field_groupId
            java.lang.String r0 = r0.getMd5()
            java.lang.String r5 = com.tencent.mm.plugin.emoji.model.EmojiLogic.p(r5, r1, r0)
            r4.f92429h = r5
            java.lang.String r5 = "MicroMsg.EmojiSendDialogUI"
            java.lang.String r0 = "select contact"
            r1 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r5, r0, r1)
            java.lang.Class<ds2.b0> r5 = ds2.b0.class
            bv4.m r0 = bv4.n0.c(r5)
            ds2.b0 r0 = (ds2.b0) r0
            r0.getClass()
            bx4.a r0 = new bx4.a
            r0.<init>()
            boolean r1 = r4.f92428g
            if (r1 == 0) goto L7e
            com.tencent.mm.storage.emotion.EmojiInfo r1 = r4.f92427f
            java.lang.String r1 = r1.field_md5
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.f182599a
            if (r1 != 0) goto L86
            goto L84
        L7e:
            java.lang.String r1 = r4.f92429h
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.f182599a
            if (r1 != 0) goto L86
        L84:
            java.lang.String r1 = ""
        L86:
            r0.o(r1)
            bv4.m r5 = bv4.n0.c(r5)
            ds2.b0 r5 = (ds2.b0) r5
            r1 = 1001(0x3e9, float:1.403E-42)
            ds2.r r1 = ds2.r.a(r1)
            ds2.u r2 = r1.f215819d
            r3 = 5
            r2.f215830a = r3
            b45.d0 r5 = (b45.d0) r5
            r5.da(r4, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.emoji.ui.EmojiSendDialogUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }
}
