package ou1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.emoji.view.AbsEmojiView;
import com.tencent.mm.feature.emoji.b0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.repairer.config.emoji.RepairerConfigEmoticonShowOriginalAllowed;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import cu1.h;
import du1.o;
import du1.p;
import du1.q;
import g4.o1;
import g4.x0;
import iw1.c0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlinx.coroutines.y0;
import qt1.s;
import rg0.j1;
import ru1.k;
import ru1.m;
import v55.c1;
import wq4.d53;
import wq4.gg0;
import wq4.r53;
import wq4.xf0;
import wq4.zv4;

/* loaded from: classes10.dex */
public final class g implements u0 {
    public long A;
    public int B;
    public final String C;

    /* renamed from: d */
    public final Context f322488d;

    /* renamed from: e */
    public final EmojiInfo f322489e;

    /* renamed from: f */
    public final boolean f322490f;

    /* renamed from: g */
    public final String f322491g;

    /* renamed from: h */
    public final int f322492h;

    /* renamed from: i */
    public final o3 f322493i;

    /* renamed from: m */
    public AbsEmojiView f322494m;

    /* renamed from: n */
    public TextView f322495n;

    /* renamed from: o */
    public TextView f322496o;

    /* renamed from: p */
    public TextView f322497p;

    /* renamed from: q */
    public View f322498q;

    /* renamed from: r */
    public final boolean f322499r;

    /* renamed from: s */
    public o f322500s;

    /* renamed from: t */
    public q f322501t;

    /* renamed from: u */
    public final View f322502u;

    /* renamed from: v */
    public final View f322503v;

    /* renamed from: w */
    public di5.a f322504w;

    /* renamed from: x */
    public di5.a f322505x;

    /* renamed from: y */
    public di5.a f322506y;

    /* renamed from: z */
    public int f322507z;

    public g(Context context, EmojiInfo emojiInfo, boolean z16, long j16, String str, String sdkRequestID, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        kotlin.jvm.internal.o.g(sdkRequestID, "sdkRequestID");
        this.f322488d = context;
        this.f322489e = emojiInfo;
        this.f322490f = z16;
        this.f322491g = sdkRequestID;
        this.f322492h = i16;
        o3 o3Var = new o3(context, 3, 1);
        this.f322493i = o3Var;
        y0.b();
        this.f322502u = LayoutInflater.from(context).inflate(R.layout.dbw, (ViewGroup) null);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.a6n, (ViewGroup) null);
        this.f322503v = viewInflate;
        this.C = "MicroMsg.EmojiStoreV3SingleProductHalfDialog";
        ((b0) n0.c(b0.class)).getClass();
        EmojiInfo emojiInfoX1 = r4.f().c().X1(emojiInfo.field_md5);
        if (emojiInfoX1 != null) {
            long j17 = emojiInfo.field_emojiFlag;
            this.f322489e = emojiInfoX1;
            emojiInfoX1.field_emojiFlag = j17;
        }
        this.f322499r = this.f322489e.field_catalog == 81;
        b();
        View view = o3Var.f198538g;
        if (view != null) {
            lq1.a.h(view, "emoticon_album_halfpanel");
        }
        View view2 = o3Var.f198538g;
        if (view2 != null) {
            lq1.a.d(view2, 32, 10, false);
        }
        View view3 = o3Var.f198538g;
        if (view3 != null) {
            lq1.a.j(view3, a());
        }
        WeButton weButton = o3Var.f198551w;
        if (weButton != null) {
            lq1.a.h(weButton, "emoticon_album_halfshare");
        }
        WeButton weButton2 = o3Var.f198551w;
        if (weButton2 != null) {
            lq1.a.j(weButton2, a());
        }
        WeButton weButton3 = o3Var.f198551w;
        if (weButton3 != null) {
            lq1.a.d(weButton3, 8, 10, false);
        }
        WeButton weButton4 = o3Var.f198550v;
        if (weButton4 != null) {
            lq1.a.h(weButton4, "emoticon_album_halfadd");
        }
        WeButton weButton5 = o3Var.f198550v;
        if (weButton5 != null) {
            lq1.a.j(weButton5, a());
        }
        WeButton weButton6 = o3Var.f198550v;
        if (weButton6 != null) {
            lq1.a.d(weButton6, 8, 10, false);
        }
        a aVar = new a(this);
        b bVar = new b(this);
        o3Var.D = aVar;
        o3Var.E = bVar;
        View viewFindViewById = viewInflate.findViewById(R.id.dbb);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        AbsEmojiView absEmojiView = (AbsEmojiView) viewFindViewById;
        this.f322494m = absEmojiView;
        WeakHashMap weakHashMap = o1.f235921a;
        x0.s(absEmojiView, 2);
        AbsEmojiView absEmojiView2 = this.f322494m;
        if (absEmojiView2 == null) {
            kotlin.jvm.internal.o.o("emojiView");
            throw null;
        }
        absEmojiView2.setStatusListener(new c(this));
        AbsEmojiView absEmojiView3 = this.f322494m;
        if (absEmojiView3 == null) {
            kotlin.jvm.internal.o.o("emojiView");
            throw null;
        }
        EmojiInfo emojiInfo2 = this.f322489e;
        absEmojiView3.setEmojiInfo(emojiInfo2);
        String md52 = emojiInfo2.getMd5();
        uo4.a aVarAa = ((gz.g) ((s) n0.c(s.class))).aa();
        if (x8.K0(md52)) {
            m2.j("MicroMsg.EmojiStoreV3SingleProductHalfDialog", "no desc, emojiInfo md5 error", null);
        } else {
            String field_custom_meaning = ((h) aVarAa).u(md52);
            field_custom_meaning = field_custom_meaning == null ? "" : field_custom_meaning;
            if (x8.K0(field_custom_meaning) && !x8.K0(emojiInfo2.f183372w2)) {
                field_custom_meaning = emojiInfo2.f183372w2;
                kotlin.jvm.internal.o.f(field_custom_meaning, "meaning");
            }
            if ((field_custom_meaning.length() == 0) && !x8.K0(emojiInfo2.field_custom_meaning)) {
                field_custom_meaning = emojiInfo2.field_custom_meaning;
                kotlin.jvm.internal.o.f(field_custom_meaning, "field_custom_meaning");
            }
            View viewFindViewById2 = viewInflate.findViewById(R.id.dba);
            kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
            this.f322495n = (TextView) viewFindViewById2;
            c(field_custom_meaning);
            View viewFindViewById3 = viewInflate.findViewById(R.id.std);
            kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
            this.f322496o = (TextView) viewFindViewById3;
            long j18 = 16;
            boolean z17 = (((emojiInfo2.field_emojiFlag & j18) > 0L ? 1 : ((emojiInfo2.field_emojiFlag & j18) == 0L ? 0 : -1)) != 0) || (j16 & j18) != 0;
            int i17 = EmojiLogic.f92145a;
            Boolean boolValueOf = Boolean.valueOf(Boolean.valueOf(((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_emoticon_original_label_android, false)).booleanValue() || Boolean.valueOf(c1.f378898a.g(new RepairerConfigEmoticonShowOriginalAllowed()) == 1).booleanValue());
            kotlin.jvm.internal.o.f(boolValueOf, "isEmoticonShowOriginalAllowed(...)");
            if (boolValueOf.booleanValue() && z17) {
                TextView textView = this.f322496o;
                if (textView == null) {
                    kotlin.jvm.internal.o.o("originalTipsTv");
                    throw null;
                }
                textView.setVisibility(0);
                TextView textView2 = this.f322496o;
                if (textView2 == null) {
                    kotlin.jvm.internal.o.o("originalTipsTv");
                    throw null;
                }
                textView2.setText(context.getString(R.string.a_9));
            } else {
                TextView textView3 = this.f322496o;
                if (textView3 == null) {
                    kotlin.jvm.internal.o.o("originalTipsTv");
                    throw null;
                }
                textView3.setVisibility(8);
            }
            View viewFindViewById4 = viewInflate.findViewById(R.id.dbe);
            kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
            this.f322498q = viewFindViewById4;
            if (z16) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(4);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById4, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/widget/EmojiStoreV3SingleProductHalfDialog", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById4.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/emoji/ui/v3/widget/EmojiStoreV3SingleProductHalfDialog", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view4 = this.f322498q;
                if (view4 == null) {
                    kotlin.jvm.internal.o.o("relativeInfoRoot");
                    throw null;
                }
                View viewFindViewById5 = view4.findViewById(R.id.lt6);
                kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
                this.f322497p = (TextView) viewFindViewById5;
            } else {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById4, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/widget/EmojiStoreV3SingleProductHalfDialog", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById4.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/emoji/ui/v3/widget/EmojiStoreV3SingleProductHalfDialog", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            o3Var.j(viewInflate);
            o3Var.l(new d(this));
        }
        j1.n().f345592b.a(521, this);
        EmojiInfo emojiInfo3 = this.f322489e;
        if (!x8.K0(emojiInfo3.field_groupId)) {
            j1.n().f345592b.g(new p(emojiInfo3.field_groupId));
        }
        if (z16) {
            if (!x8.K0(emojiInfo3.field_groupId)) {
                j1.n().f345592b.a(412, this);
                this.f322501t = new q(emojiInfo3.field_groupId, 1, -1);
                j1.n().f345592b.g(this.f322501t);
            } else {
                if (x8.K0(emojiInfo3.field_designerID)) {
                    return;
                }
                j1.n().f345592b.a(239, this);
                this.f322500s = new o(emojiInfo3.field_designerID);
                j1.n().f345592b.g(this.f322500s);
            }
        }
    }

    public final Map a() {
        HashMap map = new HashMap();
        EmojiInfo emojiInfo = this.f322489e;
        String str = emojiInfo.field_groupId;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        map.put("pid", str);
        String md52 = emojiInfo.getMd5();
        map.put("emoticon_md5", md52 != null ? md52 : "");
        map.put("emoticon_type", 1);
        map.put("emoticon_enter_scene", Integer.valueOf(this.f322492h));
        map.put("emoticon_sessionid", this.f322491g);
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            r6 = this;
            com.tencent.mm.ui.widget.dialog.o3 r0 = r6.f322493i
            com.tencent.mm.ui.widget.button.WeButton r1 = r0.f198551w
            android.content.Context r2 = r6.f322488d
            if (r1 != 0) goto L9
            goto L17
        L9:
            android.content.res.Resources r3 = r2.getResources()
            r4 = 2131760221(0x7f10145d, float:1.9151456E38)
            java.lang.String r3 = r3.getString(r4)
            r1.setText(r3)
        L17:
            com.tencent.mm.ui.widget.button.WeButton r1 = r0.f198550v
            boolean r3 = r6.f322499r
            if (r1 != 0) goto L1e
            goto L3a
        L1e:
            java.lang.String r4 = "getString(...)"
            if (r3 == 0) goto L2d
            r5 = 2131755475(0x7f1001d3, float:1.914183E38)
            java.lang.String r2 = is4.a.r(r2, r5)
            kotlin.jvm.internal.o.f(r2, r4)
            goto L37
        L2d:
            r5 = 2131760419(0x7f101523, float:1.9151858E38)
            java.lang.String r2 = is4.a.r(r2, r5)
            kotlin.jvm.internal.o.f(r2, r4)
        L37:
            r1.setText(r2)
        L3a:
            if (r3 == 0) goto L65
            com.tencent.mm.ui.widget.button.WeButton r1 = r0.f198550v
            r2 = 0
            if (r1 == 0) goto L49
            boolean r1 = r1.isEnabled()
            r3 = 1
            if (r1 != r3) goto L49
            goto L4a
        L49:
            r3 = r2
        L4a:
            if (r3 == 0) goto L65
            com.tencent.mm.ui.widget.button.WeButton r1 = r0.f198550v
            if (r1 == 0) goto L56
            r3 = 2131690794(0x7f0f052a, float:1.9010642E38)
            r1.setIcon(r3)
        L56:
            com.tencent.mm.ui.widget.button.WeButton r1 = r0.f198550v
            if (r1 != 0) goto L5b
            goto L5e
        L5b:
            r1.setEnabled(r2)
        L5e:
            com.tencent.mm.ui.widget.button.WeButton r0 = r0.f198550v
            if (r0 == 0) goto L65
            r0.setBackgroundColor(r2)
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ou1.g.b():void");
    }

    public final void c(String newDesc) {
        kotlin.jvm.internal.o.g(newDesc, "newDesc");
        TextView textView = this.f322495n;
        if (textView == null) {
            kotlin.jvm.internal.o.o("descTv");
            throw null;
        }
        textView.setVisibility(newDesc.length() == 0 ? 8 : 0);
        TextView textView2 = this.f322495n;
        if (textView2 != null) {
            textView2.setText(newDesc);
        } else {
            kotlin.jvm.internal.o.o("descTv");
            throw null;
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        wu0.g gVarA;
        gg0 gg0Var;
        String str2 = this.C;
        if (n1Var == null) {
            m2.j(str2, "netScene null", null);
            return;
        }
        int type = n1Var.getType();
        m2.j(str2, "onSceneEnd: sceneType:" + type + ", errType:" + i16 + ", errCode:" + i17, null);
        Context context = this.f322488d;
        boolean z16 = this.f322490f;
        EmojiInfo emojiInfo = this.f322489e;
        if (type == 239) {
            if (i17 == 0 && (n1Var instanceof o) && kotlin.jvm.internal.o.b(n1Var, this.f322500s)) {
                d53 d53VarK = ((o) n1Var).K();
                zv4 zv4Var = d53VarK != null ? d53VarK.f397131d : null;
                if (z16) {
                    if (zv4Var == null) {
                        m2.j(str2, "updateDesignerRelativeInfo error, PersonalDesigner error, md5:" + emojiInfo.getMd5(), null);
                        return;
                    }
                    String str3 = zv4Var.f416410e;
                    if (x8.K0(str3)) {
                        m2.j(str2, "updateDesignerRelativeInfo error, designerName null, md5:" + emojiInfo.getMd5(), null);
                        View view = this.f322498q;
                        if (view == null) {
                            kotlin.jvm.internal.o.o("relativeInfoRoot");
                            throw null;
                        }
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(4);
                        Collections.reverse(arrayList);
                        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/widget/EmojiStoreV3SingleProductHalfDialog", "updateDesignerRelativeInfo", "(Lcom/tencent/mm/protocal/protobuf/PersonalDesigner;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/v3/widget/EmojiStoreV3SingleProductHalfDialog", "updateDesignerRelativeInfo", "(Lcom/tencent/mm/protocal/protobuf/PersonalDesigner;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        return;
                    }
                    nu1.a.b(this.f322489e, 3, this.f322507z, this.A, this.f322492h);
                    TextView textView = this.f322497p;
                    if (textView == null) {
                        kotlin.jvm.internal.o.o("relativeInfoTv");
                        throw null;
                    }
                    textView.setText(str3);
                    TextView textView2 = this.f322497p;
                    if (textView2 == null) {
                        kotlin.jvm.internal.o.o("relativeInfoTv");
                        throw null;
                    }
                    textView2.setOnClickListener(new e(this, zv4Var));
                    View view2 = this.f322498q;
                    if (view2 == null) {
                        kotlin.jvm.internal.o.o("relativeInfoRoot");
                        throw null;
                    }
                    TextView textView3 = (TextView) view2.findViewById(R.id.lt7);
                    if (textView3 != null) {
                        textView3.setText(is4.a.r(context, R.string.bxk));
                    }
                    String str4 = zv4Var.f416412g;
                    boolean z17 = str4 != null && str4.length() > 0;
                    View view3 = this.f322498q;
                    if (view3 == null) {
                        kotlin.jvm.internal.o.o("relativeInfoRoot");
                        throw null;
                    }
                    ((WeImageView) view3.findViewById(R.id.qw9)).setVisibility(z17 ? 0 : 8);
                    View view4 = this.f322498q;
                    if (view4 == null) {
                        kotlin.jvm.internal.o.o("relativeInfoRoot");
                        throw null;
                    }
                    ImageView imageView = (ImageView) view4.findViewById(R.id.lt5);
                    String str5 = zv4Var.f416411f;
                    if (x8.K0(str5)) {
                        if (imageView == null) {
                            return;
                        }
                        imageView.setVisibility(8);
                        return;
                    }
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    vu0.a aVarB = vu0.a.b();
                    String str6 = emojiInfo.field_groupId;
                    int i18 = cu1.f.f206118a;
                    String strO = EmojiLogic.o(m.g(), str6, str5);
                    if (x8.K0(strO)) {
                        m2.s("MicroMsg.emoji.EmojiImageLoaderManager", "get emoji loader options failed. path is null.", null);
                        gVarA = null;
                    } else {
                        wu0.f fVar = new wu0.f();
                        fVar.f417280a = true;
                        fVar.f417281b = true;
                        fVar.f417285f = strO;
                        fVar.f417299t = true;
                        gVarA = fVar.a();
                    }
                    aVarB.h(str5, imageView, gVarA);
                    View view5 = this.f322498q;
                    if (view5 == null) {
                        kotlin.jvm.internal.o.o("relativeInfoRoot");
                        throw null;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(0);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view5, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/widget/EmojiStoreV3SingleProductHalfDialog", "updateDesignerRelativeInfo", "(Lcom/tencent/mm/protocal/protobuf/PersonalDesigner;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view5.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view5, "com/tencent/mm/plugin/emoji/ui/v3/widget/EmojiStoreV3SingleProductHalfDialog", "updateDesignerRelativeInfo", "(Lcom/tencent/mm/protocal/protobuf/PersonalDesigner;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    return;
                }
                return;
            }
            return;
        }
        if (type != 412) {
            if (type == 521 && i17 == 0) {
                String strU = ((h) ((gz.g) ((s) n0.c(s.class))).aa()).u(emojiInfo.getMd5());
                String str7 = strU != null ? strU : "";
                if (x8.K0(str7)) {
                    return;
                }
                c(str7);
                return;
            }
            return;
        }
        if (i17 == 0 && (n1Var instanceof q) && kotlin.jvm.internal.o.b(n1Var, this.f322501t)) {
            new xf0();
            xf0 xf0Var = ((r53) ((q) n1Var).f216129d.f66621b.f66604a).f408766d;
            if (xf0Var == null) {
                gg0Var = null;
            } else {
                gg0Var = new gg0();
                gg0Var.f399879o = xf0Var.f414262q;
                gg0Var.f399872e = xf0Var.f414253e;
                gg0Var.f399873f = xf0Var.f414254f;
                gg0Var.f399878n = xf0Var.f414259n;
                gg0Var.f399874g = xf0Var.f414255g;
                gg0Var.f399880p = xf0Var.f414263r;
                gg0Var.f399877m = xf0Var.f414258m;
                gg0Var.f399876i = xf0Var.f414257i;
                gg0Var.f399884t = xf0Var.f414265t;
                gg0Var.f399885u = xf0Var.f414266u;
                gg0Var.f399871d = xf0Var.f414252d;
                gg0Var.B = xf0Var.I;
                gg0Var.A = xf0Var.H;
            }
            if (z16) {
                if (gg0Var == null) {
                    m2.j(str2, "updateEmotionRelativeInfo error, EmotionSummary error, md5:" + emojiInfo.getMd5(), null);
                    return;
                }
                if (x8.K0(gg0Var.f399873f)) {
                    m2.j(str2, "updateEmotionRelativeInfo error, emotion pack name null, md5:" + emojiInfo.getMd5(), null);
                    View view6 = this.f322498q;
                    if (view6 == null) {
                        kotlin.jvm.internal.o.o("relativeInfoRoot");
                        throw null;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(4);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view6, arrayList3.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/widget/EmojiStoreV3SingleProductHalfDialog", "updateEmotionRelativeInfo", "(Lcom/tencent/mm/protocal/protobuf/EmotionSummary;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view6.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view6, "com/tencent/mm/plugin/emoji/ui/v3/widget/EmojiStoreV3SingleProductHalfDialog", "updateEmotionRelativeInfo", "(Lcom/tencent/mm/protocal/protobuf/EmotionSummary;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    return;
                }
                nu1.a.b(this.f322489e, 3, this.f322507z, this.A, this.f322492h);
                if (kotlin.jvm.internal.o.b(gg0Var.f399871d, emojiInfo.field_groupId)) {
                    TextView textView4 = this.f322497p;
                    if (textView4 == null) {
                        kotlin.jvm.internal.o.o("relativeInfoTv");
                        throw null;
                    }
                    textView4.setText(gg0Var.f399873f);
                    TextView textView5 = this.f322497p;
                    if (textView5 == null) {
                        kotlin.jvm.internal.o.o("relativeInfoTv");
                        throw null;
                    }
                    textView5.setOnClickListener(new f(this, gg0Var));
                }
                View view7 = this.f322498q;
                if (view7 == null) {
                    kotlin.jvm.internal.o.o("relativeInfoRoot");
                    throw null;
                }
                TextView textView6 = (TextView) view7.findViewById(R.id.lt7);
                if (textView6 != null) {
                    textView6.setText(is4.a.r(context, R.string.bxl));
                }
                View view8 = this.f322498q;
                if (view8 == null) {
                    kotlin.jvm.internal.o.o("relativeInfoRoot");
                    throw null;
                }
                ((ImageView) view8.findViewById(R.id.qw9)).setVisibility(8);
                String str8 = gg0Var.f399872e;
                View view9 = this.f322498q;
                if (view9 == null) {
                    kotlin.jvm.internal.o.o("relativeInfoRoot");
                    throw null;
                }
                ImageView imageView2 = (ImageView) view9.findViewById(R.id.lt5);
                if (!x8.K0(str8)) {
                    if (imageView2 != null) {
                        imageView2.setVisibility(0);
                    }
                    if (k.b(gg0Var.f399871d)) {
                        vu0.a.b().g("", imageView2);
                        if (imageView2 != null) {
                            imageView2.setImageResource(R.drawable.icon_002_cover);
                        }
                    } else {
                        vu0.a aVarB2 = vu0.a.b();
                        String str9 = gg0Var.f399872e;
                        aVarB2.h(str9, imageView2, cu1.f.b(gg0Var.f399871d, str9));
                    }
                } else if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
                View view10 = this.f322498q;
                if (view10 == null) {
                    kotlin.jvm.internal.o.o("relativeInfoRoot");
                    throw null;
                }
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view10, arrayList4.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/widget/EmojiStoreV3SingleProductHalfDialog", "updateEmotionRelativeInfo", "(Lcom/tencent/mm/protocal/protobuf/EmotionSummary;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view10.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view10, "com/tencent/mm/plugin/emoji/ui/v3/widget/EmojiStoreV3SingleProductHalfDialog", "updateEmotionRelativeInfo", "(Lcom/tencent/mm/protocal/protobuf/EmotionSummary;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }
}
