package t32;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.a30;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes9.dex */
public class b0 extends wm.a {

    /* renamed from: e */
    public final Fragment f360388e;

    /* renamed from: f */
    public final String f360389f;

    /* renamed from: g */
    public final int f360390g;

    /* renamed from: h */
    public final int f360391h;

    /* renamed from: i */
    public final int f360392i;

    /* renamed from: m */
    public final int f360393m;

    /* renamed from: n */
    public final ArrayList f360394n;

    /* renamed from: o */
    public final HashMap f360395o;

    /* renamed from: p */
    public int f360396p;

    /* renamed from: q */
    public int f360397q;

    /* renamed from: r */
    public u f360398r;

    /* renamed from: s */
    public v f360399s;

    public b0(Fragment fragment) {
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f360388e = fragment;
        this.f360389f = "Finder.ConversationAdapter";
        this.f360390g = 1;
        this.f360391h = 2;
        this.f360392i = 1;
        this.f360393m = 2;
        this.f360394n = new ArrayList();
        this.f360395o = new HashMap();
        this.f360396p = 1;
        this.f360397q = 2;
    }

    public static final void y(b0 b0Var, t tVar) {
        int iNextIndex;
        b0Var.getClass();
        int i16 = tVar.field_type;
        HashMap map = b0Var.f360395o;
        ArrayList arrayList = b0Var.f360394n;
        if (i16 == 1 && b0Var.f360396p == 1 && b0Var.f360397q == 2) {
            t tVarA = (t) map.get("findersayhisessionholder");
            if (tVarA == null) {
                tVarA = a30.f119328e.a();
                tVarA.field_sessionId = "findersayhisessionholder";
                tVarA.field_talker = "findersayhisessionholder";
                tVarA.field_placedFlag = 1000L;
                tVarA.field_type = 100;
                tVarA.field_scene = 2;
                Context context = b0Var.f360388e.getContext();
                if (context == null) {
                    context = a3.f181960a;
                }
                kotlin.jvm.internal.o.d(context);
                tVarA.field_senderUserName = np2.c.e(context);
                tVarA.D0();
                map.put("findersayhisessionholder", tVarA);
            }
            tVarA.field_unReadCount += tVar.field_unReadCount;
            tVarA.field_digest = tVar.field_digest;
            tVarA.field_updateTime = tVar.field_updateTime;
            tVarA.field_readStatus = tVar.field_readStatus;
            int iIndexOf = arrayList.indexOf(tVarA);
            if (iIndexOf >= 0) {
                b0Var.o(iIndexOf);
                return;
            } else {
                arrayList.add(0, tVarA);
                b0Var.p(iIndexOf);
                return;
            }
        }
        if ((i16 != 3 && i16 != 200) || b0Var.f360396p != 1 || b0Var.f360397q != 1) {
            int iA0 = ph5.n0.a0(arrayList, (t) map.get(tVar.field_sessionId));
            if (iA0 >= 0) {
                arrayList.remove(iA0);
                b0Var.r(iA0);
            }
            tVar.D0();
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                } else {
                    if (((t) listIterator.previous()).field_placedFlag > 0) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                }
            }
            int i17 = iNextIndex >= 0 ? iNextIndex + 1 : 0;
            arrayList.add(i17, tVar);
            b0Var.p(i17);
            map.remove(tVar.field_sessionId);
            String field_sessionId = tVar.field_sessionId;
            kotlin.jvm.internal.o.f(field_sessionId, "field_sessionId");
            map.put(field_sessionId, tVar);
            return;
        }
        t tVarA2 = (t) map.get("finderaliassessionholder");
        if (tVarA2 == null) {
            tVarA2 = a30.f119328e.a();
            tVarA2.field_sessionId = "finderaliassessionholder";
            tVarA2.field_talker = "finderaliassessionholder";
            tVarA2.field_placedFlag = 0L;
            tVarA2.field_type = 200;
            tVarA2.field_scene = 1;
            tVarA2.D0();
            map.put("finderaliassessionholder", tVarA2);
        }
        tVarA2.field_unReadCount += tVar.field_unReadCount;
        tVarA2.field_digest = tVar.field_digest;
        tVarA2.field_updateTime = tVar.field_updateTime;
        tVarA2.field_readStatus = tVar.field_readStatus;
        int iIndexOf2 = arrayList.indexOf(tVarA2);
        if (iIndexOf2 >= 0) {
            b0Var.o(iIndexOf2);
        } else {
            arrayList.add(0, tVarA2);
            b0Var.p(iIndexOf2);
        }
    }

    public t A(int i16) {
        Object obj = this.f360394n.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        return (t) obj;
    }

    @Override // androidx.recyclerview.widget.c2
    /* renamed from: C */
    public wm.j onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.afr, parent, false);
        int i17 = R.id.a9o;
        ImageView imageView = (ImageView) q5.b.a(viewInflate, R.id.a9o);
        if (imageView != null) {
            i17 = R.id.cik;
            ImageView imageView2 = (ImageView) q5.b.a(viewInflate, R.id.cik);
            if (imageView2 != null) {
                i17 = R.id.civ;
                TextView textView = (TextView) q5.b.a(viewInflate, R.id.civ);
                if (textView != null) {
                    i17 = R.id.cua;
                    TextView textView2 = (TextView) q5.b.a(viewInflate, R.id.cua);
                    if (textView2 != null) {
                        LinearLayout linearLayout = (LinearLayout) viewInflate;
                        int i18 = R.id.he7;
                        TextView textView3 = (TextView) q5.b.a(viewInflate, R.id.he7);
                        if (textView3 != null) {
                            i18 = R.id.o7m;
                            TextView textView4 = (TextView) q5.b.a(viewInflate, R.id.o7m);
                            if (textView4 != null) {
                                i18 = R.id.o_4;
                                TextView textView5 = (TextView) q5.b.a(viewInflate, R.id.o_4);
                                if (textView5 != null) {
                                    i18 = R.id.o_5;
                                    TextView textView6 = (TextView) q5.b.a(viewInflate, R.id.o_5);
                                    if (textView6 != null) {
                                        y32.f fVar = new y32.f(linearLayout, imageView, imageView2, textView, textView2, linearLayout, textView3, textView4, textView5, textView6);
                                        kotlin.jvm.internal.o.f(linearLayout, "getRoot(...)");
                                        wm.j jVar = new wm.j(linearLayout, fVar);
                                        View itemView = jVar.itemView;
                                        kotlin.jvm.internal.o.f(itemView, "itemView");
                                        itemView.setOnLongClickListener(new y(jVar, this, itemView));
                                        itemView.setOnClickListener(new z(jVar, this, itemView));
                                        return jVar;
                                    }
                                }
                            }
                        }
                        i17 = i18;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i17)));
    }

    public final void F(String sessionId) {
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        HashMap map = this.f360395o;
        t tVar = (t) map.get(sessionId);
        ArrayList arrayList = this.f360394n;
        int iA0 = ph5.n0.a0(arrayList, tVar);
        if (iA0 < 0 || iA0 >= arrayList.size()) {
            return;
        }
        arrayList.remove(iA0);
        map.remove(sessionId);
        r(iA0);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f360394n.size();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:327|(1:329)|330|(1:332)(1:333)|(2:475|334)|(2:336|(1:353)(10:340|341|481|342|(1:344)(1:345)|346|(2:348|(21:350|(1:352)|356|(1:358)(1:359)|360|361|483|(2:367|(2:371|372)(1:370))(3:364|365|366)|373|485|374|(1:376)(1:377)|378|(1:387)(4:479|382|383|384)|388|389|(2:392|390)|487|393|(1:395)(1:396)|(3:403|(1:405)(1:406)|(16:413|414|(1:423)|424|(2:427|425)|488|(1:(1:433))(1:430)|(1:435)|(1:439)|440|441|473|442|443|477|444)(9:408|(1:410)(1:411)|(0)|414|(4:416|418|420|423)|424|(1:425)|488|(10:(1:433)|(0)|(2:437|439)|440|441|473|442|443|477|444)(0)))(9:398|(1:400)(1:401)|(0)|414|(0)|424|(1:425)|488|(0)(0))))|(1:470)(3:460|(1:462)(1:463)|(2:465|(2:469|490))(0))|471|472))(1:354)|355|356|(0)(0)|360|361|483|(2:367|(8:371|372|373|485|374|(0)(0)|378|(9:380|387|388|389|(1:390)|487|393|(0)(0)|(0)(0))(0))(0))(0)|(0)(0)|471|472) */
    /* JADX WARN: Code restructure failed: missing block: B:452:0x04b5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:358:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x030d A[Catch: Exception -> 0x04b5, TRY_LEAVE, TryCatch #5 {Exception -> 0x04b5, blocks: (B:366:0x02e1, B:370:0x02f7, B:371:0x030d), top: B:483:0x02d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0321 A[Catch: Exception -> 0x04b1, TryCatch #6 {Exception -> 0x04b1, blocks: (B:374:0x0319, B:376:0x0321, B:378:0x0352, B:384:0x0361, B:388:0x0396, B:392:0x03ae, B:393:0x03b4, B:398:0x03c5, B:414:0x03eb, B:416:0x03f7, B:418:0x03fd, B:420:0x0403, B:423:0x040b, B:424:0x040e, B:427:0x0418, B:430:0x0428, B:435:0x045d, B:439:0x047c, B:440:0x0493, B:433:0x0444, B:403:0x03d0, B:408:0x03db, B:413:0x03e6, B:387:0x038e, B:377:0x0345), top: B:485:0x0319 }] */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0345 A[Catch: Exception -> 0x04b1, TryCatch #6 {Exception -> 0x04b1, blocks: (B:374:0x0319, B:376:0x0321, B:378:0x0352, B:384:0x0361, B:388:0x0396, B:392:0x03ae, B:393:0x03b4, B:398:0x03c5, B:414:0x03eb, B:416:0x03f7, B:418:0x03fd, B:420:0x0403, B:423:0x040b, B:424:0x040e, B:427:0x0418, B:430:0x0428, B:435:0x045d, B:439:0x047c, B:440:0x0493, B:433:0x0444, B:403:0x03d0, B:408:0x03db, B:413:0x03e6, B:387:0x038e, B:377:0x0345), top: B:485:0x0319 }] */
    /* JADX WARN: Removed duplicated region for block: B:387:0x038e A[Catch: Exception -> 0x04b1, TryCatch #6 {Exception -> 0x04b1, blocks: (B:374:0x0319, B:376:0x0321, B:378:0x0352, B:384:0x0361, B:388:0x0396, B:392:0x03ae, B:393:0x03b4, B:398:0x03c5, B:414:0x03eb, B:416:0x03f7, B:418:0x03fd, B:420:0x0403, B:423:0x040b, B:424:0x040e, B:427:0x0418, B:430:0x0428, B:435:0x045d, B:439:0x047c, B:440:0x0493, B:433:0x0444, B:403:0x03d0, B:408:0x03db, B:413:0x03e6, B:387:0x038e, B:377:0x0345), top: B:485:0x0319 }] */
    /* JADX WARN: Removed duplicated region for block: B:392:0x03ae A[Catch: Exception -> 0x04b1, LOOP:0: B:390:0x03aa->B:392:0x03ae, LOOP_END, TRY_ENTER, TryCatch #6 {Exception -> 0x04b1, blocks: (B:374:0x0319, B:376:0x0321, B:378:0x0352, B:384:0x0361, B:388:0x0396, B:392:0x03ae, B:393:0x03b4, B:398:0x03c5, B:414:0x03eb, B:416:0x03f7, B:418:0x03fd, B:420:0x0403, B:423:0x040b, B:424:0x040e, B:427:0x0418, B:430:0x0428, B:435:0x045d, B:439:0x047c, B:440:0x0493, B:433:0x0444, B:403:0x03d0, B:408:0x03db, B:413:0x03e6, B:387:0x038e, B:377:0x0345), top: B:485:0x0319 }] */
    /* JADX WARN: Removed duplicated region for block: B:395:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x03c5 A[Catch: Exception -> 0x04b1, TryCatch #6 {Exception -> 0x04b1, blocks: (B:374:0x0319, B:376:0x0321, B:378:0x0352, B:384:0x0361, B:388:0x0396, B:392:0x03ae, B:393:0x03b4, B:398:0x03c5, B:414:0x03eb, B:416:0x03f7, B:418:0x03fd, B:420:0x0403, B:423:0x040b, B:424:0x040e, B:427:0x0418, B:430:0x0428, B:435:0x045d, B:439:0x047c, B:440:0x0493, B:433:0x0444, B:403:0x03d0, B:408:0x03db, B:413:0x03e6, B:387:0x038e, B:377:0x0345), top: B:485:0x0319 }] */
    /* JADX WARN: Removed duplicated region for block: B:403:0x03d0 A[Catch: Exception -> 0x04b1, TryCatch #6 {Exception -> 0x04b1, blocks: (B:374:0x0319, B:376:0x0321, B:378:0x0352, B:384:0x0361, B:388:0x0396, B:392:0x03ae, B:393:0x03b4, B:398:0x03c5, B:414:0x03eb, B:416:0x03f7, B:418:0x03fd, B:420:0x0403, B:423:0x040b, B:424:0x040e, B:427:0x0418, B:430:0x0428, B:435:0x045d, B:439:0x047c, B:440:0x0493, B:433:0x0444, B:403:0x03d0, B:408:0x03db, B:413:0x03e6, B:387:0x038e, B:377:0x0345), top: B:485:0x0319 }] */
    /* JADX WARN: Removed duplicated region for block: B:413:0x03e6 A[Catch: Exception -> 0x04b1, TryCatch #6 {Exception -> 0x04b1, blocks: (B:374:0x0319, B:376:0x0321, B:378:0x0352, B:384:0x0361, B:388:0x0396, B:392:0x03ae, B:393:0x03b4, B:398:0x03c5, B:414:0x03eb, B:416:0x03f7, B:418:0x03fd, B:420:0x0403, B:423:0x040b, B:424:0x040e, B:427:0x0418, B:430:0x0428, B:435:0x045d, B:439:0x047c, B:440:0x0493, B:433:0x0444, B:403:0x03d0, B:408:0x03db, B:413:0x03e6, B:387:0x038e, B:377:0x0345), top: B:485:0x0319 }] */
    /* JADX WARN: Removed duplicated region for block: B:416:0x03f7 A[Catch: Exception -> 0x04b1, TryCatch #6 {Exception -> 0x04b1, blocks: (B:374:0x0319, B:376:0x0321, B:378:0x0352, B:384:0x0361, B:388:0x0396, B:392:0x03ae, B:393:0x03b4, B:398:0x03c5, B:414:0x03eb, B:416:0x03f7, B:418:0x03fd, B:420:0x0403, B:423:0x040b, B:424:0x040e, B:427:0x0418, B:430:0x0428, B:435:0x045d, B:439:0x047c, B:440:0x0493, B:433:0x0444, B:403:0x03d0, B:408:0x03db, B:413:0x03e6, B:387:0x038e, B:377:0x0345), top: B:485:0x0319 }] */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0418 A[Catch: Exception -> 0x04b1, LOOP:1: B:425:0x0414->B:427:0x0418, LOOP_END, TryCatch #6 {Exception -> 0x04b1, blocks: (B:374:0x0319, B:376:0x0321, B:378:0x0352, B:384:0x0361, B:388:0x0396, B:392:0x03ae, B:393:0x03b4, B:398:0x03c5, B:414:0x03eb, B:416:0x03f7, B:418:0x03fd, B:420:0x0403, B:423:0x040b, B:424:0x040e, B:427:0x0418, B:430:0x0428, B:435:0x045d, B:439:0x047c, B:440:0x0493, B:433:0x0444, B:403:0x03d0, B:408:0x03db, B:413:0x03e6, B:387:0x038e, B:377:0x0345), top: B:485:0x0319 }] */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0426 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:431:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x045d A[Catch: Exception -> 0x04b1, TryCatch #6 {Exception -> 0x04b1, blocks: (B:374:0x0319, B:376:0x0321, B:378:0x0352, B:384:0x0361, B:388:0x0396, B:392:0x03ae, B:393:0x03b4, B:398:0x03c5, B:414:0x03eb, B:416:0x03f7, B:418:0x03fd, B:420:0x0403, B:423:0x040b, B:424:0x040e, B:427:0x0418, B:430:0x0428, B:435:0x045d, B:439:0x047c, B:440:0x0493, B:433:0x0444, B:403:0x03d0, B:408:0x03db, B:413:0x03e6, B:387:0x038e, B:377:0x0345), top: B:485:0x0319 }] */
    /* JADX WARN: Removed duplicated region for block: B:460:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x0522  */
    /* JADX WARN: Type inference failed for: r18v12, types: [com.tencent.mm.feature.finder.live.v4] */
    /* JADX WARN: Type inference failed for: r18v13, types: [b32.g1, pp2.la] */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r29, int r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t32.b0.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // wm.a
    public List v() {
        return this.f360394n;
    }

    @Override // wm.a
    public void w(boolean z16, List convs) {
        kotlin.jvm.internal.o.g(convs, "convs");
        ah0.v.V(new a0(this, convs, z16));
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((q32.a) ((oh5.n) a20.f119216s7).getValue()).p()).booleanValue() || this.f360396p == 2) {
            ((rd5.t0) rd5.t0.f344539d).p(new w(convs));
        }
    }

    @Override // wm.a
    public boolean x(String str, ht4.u0 u0Var) {
        Object next;
        if (str == null || u0Var == null) {
            return false;
        }
        Object obj = u0Var.f264845d;
        boolean z16 = obj instanceof t;
        String str2 = this.f360389f;
        if (z16) {
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.conv.FinderConversation");
            t tVar = (t) obj;
            if (tVar.field_scene != this.f360397q) {
                m2.j(str2, "conv.field_scene:" + tVar.field_scene + " != conveScene:" + this.f360397q, null);
                return false;
            }
            ah0.v.V(new x(this, u0Var));
        } else {
            if (!(obj instanceof String)) {
                return false;
            }
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
            if (!(((String) obj).length() > 0)) {
                return false;
            }
            Object obj2 = u0Var.f264845d;
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.String");
            String str3 = (String) obj2;
            ArrayList arrayList = this.f360394n;
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                t tVar2 = (t) next;
                d3 d3Var = tVar2.f360516w1;
                if (kotlin.jvm.internal.o.b(d3Var != null ? d3Var.h1() : null, str3) || kotlin.jvm.internal.o.b(tVar2.field_talker, str3)) {
                    break;
                }
            }
            t tVar3 = (t) next;
            if (tVar3 != null) {
                m2.j(str2, "[onContactStorageChange] username=".concat(str3), null);
                tVar3.D0();
                int iIndexOf = arrayList.indexOf(tVar3);
                if (iIndexOf >= 0 && iIndexOf < arrayList.size()) {
                    o(iIndexOf);
                }
            }
        }
        return true;
    }
}
