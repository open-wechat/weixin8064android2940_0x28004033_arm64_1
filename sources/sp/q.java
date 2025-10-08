package sp;

import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.AnimateEmojiReportStruct;
import com.tencent.mm.feature.emoji.api.u6;
import com.tencent.mm.feature.emoji.la;
import com.tencent.mm.plugin.gif.MMGIFException;
import com.tencent.mm.plugin.gif.u;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.component.c8;
import com.tencent.mm.ui.chatting.component.j8;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public FrameLayout f357814a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f357815b = new int[2];

    /* renamed from: c, reason: collision with root package name */
    public final n f357816c = new n();

    /* renamed from: d, reason: collision with root package name */
    public final f f357817d = new o(this);

    /* renamed from: e, reason: collision with root package name */
    public String f357818e;

    /* renamed from: f, reason: collision with root package name */
    public p f357819f;

    public final boolean a(i8 msgInfo) throws Throwable {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        String strB = s.f357820a.b(msgInfo);
        boolean z16 = true;
        if (strB == null || strB.length() == 0) {
            return false;
        }
        String strD = msgInfo.S2() ? ru1.m.d(strB) : ru1.m.n(strB);
        if (strD != null && strD.length() != 0) {
            z16 = false;
        }
        if (!z16) {
            c(msgInfo, 0, String.valueOf(msgInfo.getMsgId()), strB, strD);
        }
        return false;
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
     */
    public final int b(i8 msgInfo, int i16) throws Throwable {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        List listC = s.f357820a.c(msgInfo);
        if (listC.isEmpty()) {
            return 0;
        }
        LinkedList linkedList = (LinkedList) listC;
        int size = linkedList.size();
        while (i16 < size) {
            String str = (String) linkedList.get(i16);
            String strD = ru1.m.d(str);
            if (!(strD == null || strD.length() == 0)) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(msgInfo.getMsgId());
                sb6.append('_');
                sb6.append(i16);
                String key = sb6.toString();
                Object obj = null;
                m2.j("MicroMsg.EmojiDynamicController", "checkMatchPatMsg: " + key, null);
                n nVar = this.f357816c;
                nVar.getClass();
                kotlin.jvm.internal.o.g(key, "key");
                Iterator it = nVar.f357812a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (kotlin.jvm.internal.o.b(((m) next).f357794a, key)) {
                        obj = next;
                        break;
                    }
                }
                if (((m) obj) == null) {
                    c(msgInfo, i16, key, str, strD);
                }
            }
            i16++;
        }
        return linkedList.size();
    }

    public final m c(i8 i8Var, int i16, String str, String str2, String emojiKey) throws Throwable {
        Object next;
        f fVar;
        i8Var.getClass();
        n nVar = this.f357816c;
        nVar.getClass();
        m mVar = new m();
        ArrayList arrayList = nVar.f357812a;
        arrayList.add(mVar);
        mVar.f357796c = i8Var.getMsgId();
        String strV0 = i8Var.V0();
        kotlin.jvm.internal.o.f(strV0, "getTalker(...)");
        mVar.f357795b = strV0;
        kotlin.jvm.internal.o.g(str, "<set-?>");
        mVar.f357794a = str;
        mVar.f357797d = i8Var.getType();
        mVar.f357798e = this.f357814a;
        mVar.f357811r = this.f357817d;
        boolean z16 = false;
        if (i8Var.J0() == 1) {
            AnimateEmojiReportStruct animateEmojiReportStruct = new AnimateEmojiReportStruct();
            mVar.f357810q = animateEmojiReportStruct;
            animateEmojiReportStruct.f52460h = iq.a.f271869a ? 1 : 0;
            iq.a.f271869a = false;
        }
        AnimateEmojiReportStruct animateEmojiReportStruct2 = mVar.f357810q;
        if (animateEmojiReportStruct2 != null) {
            animateEmojiReportStruct2.f52461i = animateEmojiReportStruct2.b("ChatId", this.f357818e, true);
        }
        AnimateEmojiReportStruct animateEmojiReportStruct3 = mVar.f357810q;
        if (animateEmojiReportStruct3 != null) {
            animateEmojiReportStruct3.f52456d = animateEmojiReportStruct3.b("Content", str2, true);
        }
        kotlin.jvm.internal.o.g(emojiKey, "emojiKey");
        m2.j("MicroMsg.EmojiDynamicController", "setPlayingKey: ".concat(emojiKey), null);
        Iterator it = s.f357824e.f357782c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((c) next).f357776b, emojiKey)) {
                break;
            }
        }
        c cVar = (c) next;
        if (cVar != null) {
            String filePath = lq.s.f299225a.b() + cVar.f357777c;
            if (w6.k(filePath)) {
                kotlin.jvm.internal.o.g(filePath, "filePath");
                mVar.f357804k = cVar;
                if (cVar.f357778d != null && (fVar = mVar.f357811r) != null) {
                    String msgTalker = mVar.f357795b;
                    String animKey = mVar.f357794a;
                    kotlin.jvm.internal.o.g(msgTalker, "msgTalker");
                    kotlin.jvm.internal.o.g(animKey, "animKey");
                    p pVar = ((o) fVar).f357813a.f357819f;
                    if (pVar != null) {
                        j8 j8Var = ((c8) pVar).f187168a;
                        String str3 = j8Var.f187575e;
                        StringBuilder sb6 = new StringBuilder("onScreenEffect: msg:");
                        d dVar = cVar.f357778d;
                        sb6.append(dVar != null ? Integer.valueOf(dVar.f357779b) : null);
                        sb6.append(", ");
                        d dVar2 = cVar.f357778d;
                        sb6.append(dVar2 != null ? Integer.valueOf(dVar2.f357780c) : null);
                        m2.j(str3, sb6.toString(), null);
                        if (!j8Var.f187576f) {
                            j8Var.i0().P();
                        }
                    }
                }
                try {
                    mVar.f357802i = new u(w6.O(filePath, 0, -1));
                    AnimateEmojiReportStruct animateEmojiReportStruct4 = mVar.f357810q;
                    if (animateEmojiReportStruct4 != null) {
                        animateEmojiReportStruct4.f52458f = 1;
                    }
                } catch (Exception e16) {
                    m2.n("MicroMsg.EmojiAnimViewHolder", e16, "create anim", new Object[0]);
                    if (e16 instanceof MMGIFException) {
                        g0.INSTANCE.y(711, 21);
                        AnimateEmojiReportStruct animateEmojiReportStruct5 = mVar.f357810q;
                        if (animateEmojiReportStruct5 != null) {
                            animateEmojiReportStruct5.f52458f = 2;
                        }
                        if (animateEmojiReportStruct5 != null) {
                            animateEmojiReportStruct5.f52459g = 1;
                        }
                    }
                }
                u uVar = mVar.f357802i;
                int i17 = uVar != null ? uVar.f133741x : 1;
                if (uVar != null) {
                    uVar.Q = i17;
                }
                if (uVar != null) {
                    ((la) ((u6) n0.c(u6.class))).aa(uVar.S, 0L);
                }
                u uVar2 = mVar.f357802i;
                if (uVar2 != null) {
                    uVar2.f133724d = false;
                }
                z16 = true;
            } else {
                s.f357820a.a();
            }
        } else {
            m2.j("MicroMsg.EmojiDynamicController", "setPlayingKey: no config", null);
        }
        if (z16) {
            AnimateEmojiReportStruct animateEmojiReportStruct6 = mVar.f357810q;
            if (animateEmojiReportStruct6 != null) {
                animateEmojiReportStruct6.f52457e = 1;
            }
        } else {
            AnimateEmojiReportStruct animateEmojiReportStruct7 = mVar.f357810q;
            if (animateEmojiReportStruct7 != null) {
                animateEmojiReportStruct7.f52457e = 2;
            }
            if (animateEmojiReportStruct7 != null) {
                animateEmojiReportStruct7.k();
            }
            arrayList.remove(mVar);
        }
        return mVar;
    }

    public final void d() {
        StringBuilder sb6 = new StringBuilder("onStop: ");
        n nVar = this.f357816c;
        sb6.append(nVar.f357812a.size());
        m2.j("MicroMsg.EmojiDynamicController", sb6.toString(), null);
        ArrayList arrayList = nVar.f357812a;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m mVar = (m) it.next();
            mVar.getClass();
            m2.j("MicroMsg.EmojiAnimViewHolder", "stop: ", null);
            mVar.b();
        }
        arrayList.clear();
    }

    public final void e(b viewProvider) {
        boolean zA;
        FrameLayout frameLayout;
        kotlin.jvm.internal.o.g(viewProvider, "viewProvider");
        n nVar = this.f357816c;
        int size = nVar.f357812a.size();
        int[] rootLocation = this.f357815b;
        if (size > 0 && (frameLayout = this.f357814a) != null) {
            frameLayout.getLocationInWindow(rootLocation);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = nVar.f357812a;
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            m mVar = (m) it.next();
            com.tencent.mm.ui.chatting.component.i8 i8Var = (com.tencent.mm.ui.chatting.component.i8) viewProvider;
            View viewB = i8Var.b(mVar.f357796c);
            if (viewB != null) {
                zA = mVar.a(i8Var.a(viewB, mVar.f357794a));
                kotlin.jvm.internal.o.g(rootLocation, "rootLocation");
                MMNeat7extView mMNeat7extView = mVar.f357800g;
                if ((mMNeat7extView != null ? mMNeat7extView.getLayout() : null) != null) {
                    RectF rectFA = a.f357774a.a(mMNeat7extView);
                    int[] iArr = new int[2];
                    mMNeat7extView.getLocationInWindow(iArr);
                    int i16 = iArr[0] - rootLocation[0];
                    int i17 = iArr[1] - rootLocation[1];
                    boolean zIsEmpty = rectFA.isEmpty();
                    RectF rectF = mVar.f357803j;
                    if (zIsEmpty) {
                        mMNeat7extView.post(new i(mMNeat7extView, mVar, i16, i17));
                        rectFA.set(rectF);
                    } else {
                        rectF.set(rectFA);
                    }
                    mVar.d(rectFA.centerX() + i16 + mMNeat7extView.getPaddingLeft(), rectFA.centerY() + i17 + mMNeat7extView.getPaddingTop(), (int) rectFA.width());
                } else {
                    m2.j("MicroMsg.EmojiAnimViewHolder", "updateView: no layout", null);
                }
            } else {
                zA = mVar.a(null);
            }
            if (zA) {
                arrayList.add(mVar);
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            m holder = (m) it5.next();
            kotlin.jvm.internal.o.g(holder, "holder");
            arrayList2.remove(holder);
        }
    }
}
