package gm2;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import gf5.c30;
import gl.dd;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.n;
import tw4.e1;
import wq4.v82;

/* loaded from: classes2.dex */
public final class h {

    /* renamed from: a */
    public static final h f254567a = new h();

    /* renamed from: b */
    public static final x0 f254568b = y0.b();

    /* renamed from: c */
    public static final oh5.g f254569c = oh5.h.a(f.f254565d);

    public static final void c(WeakReference contextReference, dd mention, int i16, sf2.g msg) {
        o.g(contextReference, "contextReference");
        o.g(mention, "mention");
        o.g(msg, "msg");
        v82 v82Var = mention.field_extInfo;
        if (v82Var == null) {
            m2.j("MicroMsg.TingFinderMentionRouter", "handleTingFinderMention fail, mentionExtInfo is null. position:" + i16, null);
            return;
        }
        int integer = v82Var.getInteger(6);
        if (integer != 4) {
            m2.j("MicroMsg.TingFinderMentionRouter", "bypassType is unknown:" + integer, null);
            return;
        }
        c30 c30VarH = f254567a.h(mention);
        if (c30VarH == null) {
            m2.j("MicroMsg.TingFinderMentionRouter", "handleTingFinderMention fail, bypassMessage is null. position:" + i16, null);
            return;
        }
        int i17 = c30VarH.f238773d;
        StringBuilder sb6 = new StringBuilder("handleTingFinderMention, bypassMessageType:");
        sb6.append(i17);
        sb6.append(", listen_id:");
        sb6.append(c30VarH.hasFieldNumber(1) ? c30VarH.f238774e : "");
        sb6.append(", category_id:");
        sb6.append(c30VarH.hasFieldNumber(4) ? c30VarH.f238775f : "");
        m2.j("MicroMsg.TingFinderMentionRouter", sb6.toString(), null);
        a aVar = (a) ((Map) ((n) f254569c).getValue()).get(Integer.valueOf(i17));
        if (aVar != null) {
            aVar.a(contextReference, mention, c30VarH);
            return;
        }
        m2.s("MicroMsg.TingFinderMentionRouter", "routeMap not found handler for " + i17, null);
    }

    public final b a(dd ddVar) {
        i iVarG;
        if (d(ddVar) && (iVarG = g(ddVar)) != i.f254570d) {
            if (iVarG == i.f254573g || iVarG == i.f254574h) {
                return b.f254555e;
            }
            c30 c30VarH = h(ddVar);
            if (iVarG == i.f254571e) {
                if (c30VarH != null && c30VarH.f238779m == 1) {
                    return b.f254555e;
                }
                if (c30VarH != null && c30VarH.f238779m == 7) {
                    return b.f254556f;
                }
            }
            if (iVarG == i.f254572f) {
                if (!(c30VarH != null && c30VarH.f238779m == 3)) {
                    if (!(c30VarH != null && c30VarH.f238779m == 2)) {
                        if (c30VarH != null && c30VarH.f238779m == 4) {
                            return b.f254556f;
                        }
                    }
                }
                return b.f254555e;
            }
            StringBuilder sb6 = new StringBuilder("commentCgiTypeWithMention parse error, uniCommentBypassMessage?.listenItemType: ");
            sb6.append(c30VarH != null ? Integer.valueOf(c30VarH.f238779m) : null);
            m2.e("MicroMsg.TingFinderMentionRouter", sb6.toString(), null);
            return b.f254554d;
        }
        return b.f254554d;
    }

    public final q2 b(WeakReference contextReference, long j16, long j17) {
        o.g(contextReference, "contextReference");
        return l.d(f254568b, null, null, new c(contextReference, j16, j17, null), 3, null);
    }

    public final boolean d(dd mention) {
        o.g(mention, "mention");
        if (mention.field_sourceType != 1) {
            return false;
        }
        v82 v82Var = mention.field_extInfo;
        if (v82Var == null) {
            m2.j("MicroMsg.TingFinderMentionRouter", "handleTingFinderMention fail, mentionExtInfo is null", null);
            return false;
        }
        int integer = v82Var.getInteger(6);
        if (integer == 4) {
            return true;
        }
        m2.j("MicroMsg.TingFinderMentionRouter", "bypassType is unknown:" + integer, null);
        return false;
    }

    public final r3 e(WeakReference contextReference) {
        o.g(contextReference, "contextReference");
        Activity activity = (Activity) contextReference.get();
        if (activity != null) {
            return e1.P(activity, null, activity.getString(R.string.ggd), true, false, g.f254566d);
        }
        m2.j("MicroMsg.TingFinderMentionRouter", "showToast Loading, activity is null", null);
        return null;
    }

    public final void f(WeakReference contextReference, int i16) {
        o.g(contextReference, "contextReference");
        Activity activity = (Activity) contextReference.get();
        if (activity == null) {
            m2.j("MicroMsg.TingFinderMentionRouter", "showToast fail, activity is null", null);
        } else {
            e1.i(activity, i16, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final gm2.i g(gl.dd r8) {
        /*
            r7 = this;
            java.lang.String r0 = "mention"
            kotlin.jvm.internal.o.g(r8, r0)
            boolean r0 = r7.d(r8)
            if (r0 != 0) goto Le
            gm2.i r8 = gm2.i.f254570d
            return r8
        Le:
            gf5.c30 r8 = r7.h(r8)
            if (r8 != 0) goto L17
            gm2.i r8 = gm2.i.f254570d
            return r8
        L17:
            int r0 = r8.f238773d
            r1 = 1
            boolean r2 = r8.hasFieldNumber(r1)
            java.lang.String r3 = ""
            if (r2 == 0) goto L25
            java.lang.String r2 = r8.f238774e
            goto L26
        L25:
            r2 = r3
        L26:
            r4 = 4
            boolean r4 = r8.hasFieldNumber(r4)
            if (r4 == 0) goto L2f
            java.lang.String r3 = r8.f238775f
        L2f:
            r4 = 0
            if (r0 != r1) goto L50
            if (r2 == 0) goto L3d
            int r5 = r2.length()
            if (r5 != 0) goto L3b
            goto L3d
        L3b:
            r5 = r4
            goto L3e
        L3d:
            r5 = r1
        L3e:
            if (r5 != 0) goto L50
            int r5 = r8.f238779m
            if (r5 <= 0) goto L50
            if (r5 == r1) goto L4d
            r8 = 7
            if (r5 != r8) goto L4a
            goto L4d
        L4a:
            gm2.i r8 = gm2.i.f254572f
            return r8
        L4d:
            gm2.i r8 = gm2.i.f254571e
            return r8
        L50:
            r5 = 2
            if (r0 != r5) goto L76
            if (r3 == 0) goto L5d
            int r6 = r3.length()
            if (r6 != 0) goto L5c
            goto L5d
        L5c:
            r1 = r4
        L5d:
            if (r1 != 0) goto L76
            int r1 = r8.f238780n
            if (r1 <= 0) goto L76
            r8 = 3
            if (r1 != r8) goto L69
            gm2.i r8 = gm2.i.f254573g
            return r8
        L69:
            if (r1 == r5) goto L73
            r8 = 8
            if (r1 == r8) goto L73
            r8 = 26
            if (r1 != r8) goto Lae
        L73:
            gm2.i r8 = gm2.i.f254574h
            return r8
        L76:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "tingFinderMentionSourceType parse error, bypassMessage.type: "
            r1.<init>(r4)
            r1.append(r0)
            java.lang.String r0 = ", listenId: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ", listenItemType: "
            r1.append(r0)
            int r0 = r8.f238779m
            r1.append(r0)
            java.lang.String r0 = ", categoryId: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", categoryItemType: "
            r1.append(r0)
            int r8 = r8.f238780n
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            r0 = 0
            java.lang.String r1 = "MicroMsg.TingFinderMentionRouter"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r8, r0)
        Lae:
            gm2.i r8 = gm2.i.f254570d
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: gm2.h.g(gl.dd):gm2.i");
    }

    public final c30 h(dd ddVar) {
        com.tencent.mm.protobuf.g byteString = ddVar.field_extInfo.getByteString(5);
        if (byteString == null || byteString.f181696a.length <= 0) {
            m2.j("MicroMsg.TingFinderMentionRouter", "uniCommentBypassMessageFromMention fail, bypassBuffer is empty", null);
            return null;
        }
        try {
            return new c30().parseFrom(byteString.g());
        } catch (Exception e16) {
            m2.s("MicroMsg.TingFinderMentionRouter", "uniCommentBypassMessageFromMention fail, parse bypassMessage error, e:" + e16.getLocalizedMessage(), null);
            return null;
        }
    }
}
