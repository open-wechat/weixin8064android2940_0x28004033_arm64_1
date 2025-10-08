package s15;

import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.adapter.k;
import com.tencent.mm.ui.chatting.component.j8;
import com.tencent.mm.ui.widget.MMNeat7extView;
import ek0.b;
import hx4.h0;
import hx4.w;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import nx4.c;
import sn0.g0;

/* loaded from: classes10.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f351468a = new HashMap(100);

    /* JADX WARN: Removed duplicated region for block: B:23:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011a A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static ek0.b a(com.tencent.mm.storage.i8 r23, java.lang.String r24, java.lang.String r25, android.graphics.RectF r26) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s15.a.a(com.tencent.mm.storage.i8, java.lang.String, java.lang.String, android.graphics.RectF):ek0.b");
    }

    public static b b(String str, long j16, String str2, String str3, boolean z16, boolean z17, c cVar, View view) {
        if (j16 < 0) {
            m2.e("MicroMsg.MagicEmojiUtils", "hy: not valid msgId", null);
            return null;
        }
        i8 i8VarCh = g0.ch(str, j16);
        if (i8VarCh == null) {
            m2.s("MicroMsg.MagicEmojiUtils", "hy: msg %d lost", Long.valueOf(j16));
            return null;
        }
        if (!z16) {
            return a(i8VarCh, str2, str3, null);
        }
        RectF rectFD = d(i8VarCh, str2, z17, cVar, view);
        if (z17 && rectFD == null) {
            return null;
        }
        return a(i8VarCh, str2, str3, rectFD);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List c(nx4.c r11, boolean r12) {
        /*
            r0 = 0
            if (r11 != 0) goto Lb
            java.lang.String r11 = "MicroMsg.MagicEmojiUtils"
            java.lang.String r12 = "hy: chatting context lost"
            com.tencent.mm.sdk.platformtools.m2.e(r11, r12, r0)
            return r0
        Lb:
            com.tencent.mm.ui.chatting.BaseChattingUIFragment r11 = r11.f315264l
            boolean r1 = r11 instanceof com.tencent.mm.ui.chatting.ChattingUIFragment
            if (r1 != 0) goto L12
            return r0
        L12:
            com.tencent.mm.ui.chatting.ChattingUIFragment r11 = (com.tencent.mm.ui.chatting.ChattingUIFragment) r11
            hx4.w r1 = r11.f186639s
            if (r1 != 0) goto L19
            return r0
        L19:
            int r2 = r11.getFirstVisiblePosition()
            com.tencent.mm.pluginsdk.ui.tools.m3 r3 = r11.j0()
            int r3 = r3.getLastVisiblePosition()
            if (r3 > r2) goto L28
            return r0
        L28:
            java.util.ArrayList r0 = new java.util.ArrayList
            r4 = 5
            r0.<init>(r4)
            r4 = 0
            r5 = r4
            r6 = r5
        L31:
            int r7 = r3 - r2
            if (r5 > r7) goto L9d
            com.tencent.mm.pluginsdk.ui.tools.m3 r7 = r11.j0()
            android.view.View r7 = r7.getChildAt(r5)
            boolean r8 = r7 instanceof android.view.ViewGroup
            if (r8 != 0) goto L42
            goto L4a
        L42:
            java.lang.Object r8 = r7.getTag()
            boolean r9 = r8 instanceof com.tencent.mm.ui.chatting.viewitems.g0
            if (r9 != 0) goto L4d
        L4a:
            int r6 = r6 + 1
            goto L9a
        L4d:
            int r9 = r5 + r2
            int r9 = r9 - r6
            r10 = r1
            com.tencent.mm.ui.chatting.adapter.k r10 = (com.tencent.mm.ui.chatting.adapter.k) r10
            com.tencent.mm.storage.i8 r9 = r10.getItem(r9)
            if (r9 != 0) goto L5a
            goto L9a
        L5a:
            com.tencent.mm.ui.chatting.viewitems.g0 r8 = (com.tencent.mm.ui.chatting.viewitems.g0) r8
            android.view.View r10 = r8.getMainContainerView()
            if (r10 == 0) goto L9a
            android.util.Pair r10 = new android.util.Pair
            r10.<init>(r9, r8)
            r0.add(r10)
            if (r12 == 0) goto L9a
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            android.view.View r8 = r8.getMainContainerView()
            android.view.ViewParent r9 = r7.getParent()
            android.view.ViewGroup r9 = (android.view.ViewGroup) r9
            r9.setClipToPadding(r4)
            android.view.ViewParent r9 = r7.getParent()
            android.view.ViewGroup r9 = (android.view.ViewGroup) r9
            r9.setClipChildren(r4)
        L84:
            if (r8 == r7) goto L9a
            android.view.ViewParent r8 = r8.getParent()
            android.view.View r8 = (android.view.View) r8
            boolean r9 = r8 instanceof android.view.ViewGroup
            if (r9 == 0) goto L84
            r9 = r8
            android.view.ViewGroup r9 = (android.view.ViewGroup) r9
            r9.setClipChildren(r4)
            r9.setClipToPadding(r4)
            goto L84
        L9a:
            int r5 = r5 + 1
            goto L31
        L9d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: s15.a.c(nx4.c, boolean):java.util.List");
    }

    public static RectF d(i8 i8Var, String animKey, boolean z16, c cVar, View view) {
        int[] iArr;
        int iWidth;
        int iHeight;
        View viewJ0 = ((k) ((w) cVar.f315255c.a(w.class))).J0(i8Var.getMsgId());
        com.tencent.mm.ui.chatting.viewitems.g0 g0Var = viewJ0 != null ? (com.tencent.mm.ui.chatting.viewitems.g0) viewJ0.getTag() : null;
        if (g0Var == null) {
            m2.s("MicroMsg.MagicEmojiUtils", "hy: msg item not found!", null);
            return null;
        }
        int[] iArr2 = new int[2];
        if (view == null) {
            iArr2[1] = 0;
            iArr2[0] = 0;
        } else {
            view.getLocationInWindow(iArr2);
        }
        if (x8.K0(animKey)) {
            View mainContainerView = g0Var.getMainContainerView();
            if (mainContainerView == null) {
                m2.j("MicroMsg.MagicEmojiUtils", "hy: not having main view", null);
                return null;
            }
            iArr = new int[2];
            mainContainerView.getLocationInWindow(iArr);
            iWidth = mainContainerView.getWidth();
            iHeight = mainContainerView.getHeight();
        } else {
            sp.b bVar = ((j8) ((h0) cVar.f315255c.a(h0.class))).f187591x;
            long msgId = i8Var.getMsgId();
            com.tencent.mm.ui.chatting.component.i8 i8Var2 = (com.tencent.mm.ui.chatting.component.i8) bVar;
            i8Var2.getClass();
            o.g(animKey, "animKey");
            RectF rectF = new RectF();
            View viewB = i8Var2.b(msgId);
            if (viewB != null) {
                MMNeat7extView mMNeat7extViewA = i8Var2.a(viewB, animKey);
                if ((mMNeat7extViewA != null ? mMNeat7extViewA.getLayout() : null) != null) {
                    RectF rectFA = sp.a.f357774a.a(mMNeat7extViewA);
                    int[] iArr3 = new int[2];
                    mMNeat7extViewA.getLocationInWindow(iArr3);
                    int i16 = iArr3[0];
                    int i17 = iArr3[1];
                    rectF.set(rectFA);
                    rectF.offset(i16 + mMNeat7extViewA.getPaddingLeft(), i17 + mMNeat7extViewA.getPaddingTop());
                } else {
                    m2.j(i8Var2.f187538b.f187575e, "updateView: no layout", null);
                }
            }
            iArr = new int[]{(int) rectF.left, (int) rectF.top};
            iWidth = (int) rectF.width();
            iHeight = (int) rectF.height();
        }
        if (z16) {
            Point point = new Point(view.getWidth(), view.getHeight());
            int i18 = iArr2[0];
            int i19 = iArr2[1];
            Rect rect = new Rect(i18, i19, point.x + i18, point.y + i19);
            int i26 = iArr[0];
            int i27 = iArr[1];
            if (!new Rect(i26, i27, iWidth + i26, iHeight + i27).intersect(rect)) {
                m2.s("MicroMsg.MagicEmojiUtils", "hy: main view not in the window location", null);
                return null;
            }
        }
        if (iArr.length < 2) {
            m2.s("MicroMsg.MagicEmojiUtils", "hy: window or view lost", null);
            return null;
        }
        float f16 = iArr[0] - iArr2[0];
        float f17 = iArr[1] - iArr2[1];
        return new RectF(f16, f17, iWidth + f16, iHeight + f17);
    }
}
