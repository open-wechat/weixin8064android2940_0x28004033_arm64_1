package com.tencent.mm.plugin.finder.viewmodel.component;

import android.graphics.Rect;
import android.graphics.RectF;
import android.text.SpannedString;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.autogen.mmdata.rpt.MagicEmojiTriggerStruct;
import com.tencent.mm.magicbrush.plugin.emoji.ui.MEHolderView;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public final class br implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dr f125885d;

    public br(dr drVar) {
        this.f125885d = drVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16;
        oh5.f0 f0Var;
        y45.m mVar;
        String str = (String) ph5.h0.B(this.f125885d.f126140e);
        if (str == null) {
            this.f125885d.f126144i = false;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMagicEmojiUIC", "stop trigger", null);
            return;
        }
        zq zqVar = (zq) this.f125885d.f126139d.get(str);
        if (zqVar == null) {
            return;
        }
        Rect rect = new Rect(0, 0, 0, 0);
        View view = zqVar.f128510a;
        if (view != null) {
            view.getGlobalVisibleRect(rect);
            if (view instanceof TextView) {
                CharSequence text = ((TextView) view).getText();
                SpannedString spannedString = text instanceof SpannedString ? (SpannedString) text : null;
                if (spannedString != null) {
                    y45.m[] mVarArr = (y45.m[]) spannedString.getSpans(0, spannedString.length(), y45.m.class);
                    kotlin.jvm.internal.o.d(mVarArr);
                    int length = mVarArr.length;
                    int i17 = 0;
                    while (true) {
                        if (i17 >= length) {
                            mVar = null;
                            break;
                        }
                        mVar = mVarArr[i17];
                        if (kotlin.jvm.internal.o.b(mVar.f429879e, "finder_thank_fireworks_icon.png")) {
                            break;
                        } else {
                            i17++;
                        }
                    }
                    if (mVar != null) {
                        RectF rectF = mVar.f429880f;
                        int i18 = rect.left + ((int) rectF.left);
                        rect.left = i18;
                        rect.top += (int) rectF.top;
                        rect.right = (int) (i18 + rectF.width());
                        rect.bottom = (int) (rect.top + rectF.height());
                    }
                }
            }
        }
        int i19 = rect.top;
        int i26 = this.f125885d.f126141f;
        rect.top = i19 - i26;
        rect.bottom -= i26;
        if (rect.width() != 0 && (i16 = rect.left) >= 0) {
            MEHolderView mEHolderView = this.f125885d.f126145m;
            if (i16 <= (mEHolderView != null ? mEHolderView.getWidth() : 0)) {
                int i27 = rect.top;
                MEHolderView mEHolderView2 = this.f125885d.f126145m;
                if (i27 <= (mEHolderView2 != null ? mEHolderView2.getHeight() : 0)) {
                    zqVar.f128510a = null;
                    RectF rectF2 = zqVar.f128511b.f221835e;
                    if (rectF2 != null) {
                        rectF2.set(rect);
                    }
                    dr drVar = this.f125885d;
                    System.currentTimeMillis();
                    drVar.getClass();
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMagicEmojiUIC", "doTrigger ".concat(str), null);
                    yt1.f fVar = (yt1.f) ((fk0.f) bv4.n0.c(fk0.f.class));
                    fVar.getClass();
                    af0.c.b("MagicFinderEmojiService", "triggerEmoji id:".concat(str), new Object[0]);
                    yt1.e eVar = fVar.f439351d;
                    if (eVar != null) {
                        dr drVar2 = (dr) eVar.f439350i;
                        drVar2.getClass();
                        zq zqVar2 = (zq) drVar2.f126139d.get(str);
                        ek0.b bVar = zqVar2 != null ? zqVar2.f128511b : null;
                        if (bVar != null) {
                            String strA = bVar.a(1, "");
                            j23.e0 e0Var = eVar.f221844f;
                            if (e0Var != null) {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                MagicEmojiTriggerStruct magicEmojiTriggerStruct = new MagicEmojiTriggerStruct();
                                magicEmojiTriggerStruct.f56222f = jCurrentTimeMillis;
                                magicEmojiTriggerStruct.f56221e = 8;
                                magicEmojiTriggerStruct.k();
                                p23.r0 r0Var = (p23.r0) e0Var;
                                r0Var.v();
                                r0Var.o("MagicEmojiSent", strA);
                                f0Var = oh5.f0.f319900a;
                            } else {
                                f0Var = null;
                            }
                            if (f0Var == null) {
                                com.tencent.mm.sdk.platformtools.m2.e("MagicEmojiFinderCommentBiz", "triggerEmoji without biz...", null);
                            }
                        }
                    }
                    dr drVar3 = this.f125885d;
                    drVar3.getClass();
                    br brVar = new br(drVar3);
                    Pattern pattern = ah0.v.f3296a;
                    com.tencent.mm.sdk.platformtools.x3.i(brVar, 700L);
                    return;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderMagicEmojiUIC", "skip Trigger", null);
        dr drVar4 = this.f125885d;
        drVar4.getClass();
        br brVar2 = new br(drVar4);
        Pattern pattern2 = ah0.v.f3296a;
        com.tencent.mm.sdk.platformtools.x3.i(brVar2, 0L);
    }
}
