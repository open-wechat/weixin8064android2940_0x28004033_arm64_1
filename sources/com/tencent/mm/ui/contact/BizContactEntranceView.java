package com.tencent.mm.ui.contact;

import android.content.Context;
import android.database.Cursor;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MaskLayout;
import com.tencent.mm.ui.lk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes7.dex */
public class BizContactEntranceView extends RelativeLayout {

    /* renamed from: n */
    public static final /* synthetic */ int f193390n = 0;

    /* renamed from: d */
    public final Context f193391d;

    /* renamed from: e */
    public View f193392e;

    /* renamed from: f */
    public View f193393f;

    /* renamed from: g */
    public TextView f193394g;

    /* renamed from: h */
    public LinearLayout f193395h;

    /* renamed from: i */
    public boolean f193396i;

    /* renamed from: m */
    public final int f193397m;

    public BizContactEntranceView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f193392e = null;
        this.f193396i = true;
        this.f193397m = 251658241;
        this.f193391d = context;
        a();
        setStatus(true);
    }

    private void setStatus(final boolean z16) {
        ((rd5.t0) rd5.t0.f344539d).p(new Runnable() { // from class: com.tencent.mm.ui.contact.BizContactEntranceView$$a
            @Override // java.lang.Runnable
            public final void run() {
                int i16;
                long j16;
                final BizContactEntranceView bizContactEntranceView = this.f193398d;
                final boolean z17 = z16;
                int i17 = BizContactEntranceView.f193390n;
                bizContactEntranceView.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                bu0.x xVarKa = bu0.x2.Ka();
                int i18 = bizContactEntranceView.f193397m;
                xVarKa.getClass();
                StringBuilder sb6 = new StringBuilder();
                sb6.append("select count(bizinfo.username) from rcontact, bizinfo where rcontact.username = bizinfo.username and (rcontact.verifyFlag & 8) != 0  and (rcontact.type & 1) != 0  and bizinfo.type = ");
                com.tencent.mm.sdk.platformtools.u2 u2Var = com.tencent.mm.storage.d3.F2;
                sb6.append(i18);
                Object[] objArr = {"gh_43f2581f6fd6", "gh_3dfda90e39d6", "gh_b4af18eac3d5", "gh_f0a92aa7146c", "gh_e087bb5b95e6", "gh_579db1f2cf89", "weixin", "gh_9639b5a92773"};
                ArrayList arrayList = new ArrayList(8);
                for (int i19 = 0; i19 < 8; i19++) {
                    Object obj = objArr[i19];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                xVarKa.x0(sb6, Collections.unmodifiableList(arrayList));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfoStorage", "getServiceBizCount, %s", sb6.toString());
                Cursor cursorRawQuery = xVarKa.rawQuery(sb6.toString(), new String[0]);
                if (cursorRawQuery != null) {
                    int i26 = cursorRawQuery.moveToFirst() ? cursorRawQuery.getInt(0) : 0;
                    cursorRawQuery.close();
                    i16 = i26;
                } else {
                    i16 = 0;
                }
                bizContactEntranceView.f193396i = i16 > 0;
                ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.ui.contact.BizContactEntranceView$$b
                    @Override // java.lang.Runnable
                    public final void run() {
                        BizContactEntranceView bizContactEntranceView2 = bizContactEntranceView;
                        View view = bizContactEntranceView2.f193393f;
                        int i27 = bizContactEntranceView2.f193396i ? 0 : 8;
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList2.add(Integer.valueOf(i27));
                        Collections.reverse(arrayList2);
                        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/ui/contact/BizContactEntranceView", "lambda$setStatus$0", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(view, "com/tencent/mm/ui/contact/BizContactEntranceView", "lambda$setStatus$0", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        bizContactEntranceView2.setVisible(z17);
                    }
                });
                if (bizContactEntranceView.f193396i) {
                    bu0.x xVarKa2 = bu0.x2.Ka();
                    xVarKa2.getClass();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfoStorage", "getLastNewBizUpdateTime, sql %s", "select updateTime from BizInfo where type = 1 and status = 1 ORDER BY updateTime DESC");
                    Cursor cursorRawQuery2 = xVarKa2.rawQuery("select updateTime from BizInfo where type = 1 and status = 1 ORDER BY updateTime DESC", new String[0]);
                    if (cursorRawQuery2 == null) {
                        j16 = 0;
                        final long jP1 = com.tencent.mm.sdk.platformtools.x8.p1(nt0.n8.b().q().l(233473, null), 0L);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizContactEntranceView", "last updateTime %d, enterTime %d", Long.valueOf(j16), Long.valueOf(jP1));
                        final long j17 = j16;
                        ((rd5.t0) rd5.t0.f344539d).B(new Runnable(j17, jP1) { // from class: com.tencent.mm.ui.contact.BizContactEntranceView$$c
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f193402d.f193394g.setVisibility(4);
                            }
                        });
                    } else if (cursorRawQuery2.moveToFirst()) {
                        j16 = cursorRawQuery2.getLong(0);
                        cursorRawQuery2.close();
                        final long jP12 = com.tencent.mm.sdk.platformtools.x8.p1(nt0.n8.b().q().l(233473, null), 0L);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizContactEntranceView", "last updateTime %d, enterTime %d", Long.valueOf(j16), Long.valueOf(jP12));
                        final long j172 = j16;
                        ((rd5.t0) rd5.t0.f344539d).B(new Runnable(j172, jP12) { // from class: com.tencent.mm.ui.contact.BizContactEntranceView$$c
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f193402d.f193394g.setVisibility(4);
                            }
                        });
                    } else {
                        cursorRawQuery2.close();
                        j16 = 0;
                        final long jP122 = com.tencent.mm.sdk.platformtools.x8.p1(nt0.n8.b().q().l(233473, null), 0L);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizContactEntranceView", "last updateTime %d, enterTime %d", Long.valueOf(j16), Long.valueOf(jP122));
                        final long j1722 = j16;
                        ((rd5.t0) rd5.t0.f344539d).B(new Runnable(j1722, jP122) { // from class: com.tencent.mm.ui.contact.BizContactEntranceView$$c
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f193402d.f193394g.setVisibility(4);
                            }
                        });
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizContactEntranceView", "biz contact Count %d, isEntranceShow %s, setStatus cost %d", Integer.valueOf(i16), Boolean.valueOf(bizContactEntranceView.f193396i), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            }
        });
    }

    public final void a() {
        View.inflate(getContext(), R.layout.kr, this);
        View viewFindViewById = findViewById(R.id.cg7);
        this.f193392e = viewFindViewById;
        this.f193393f = viewFindViewById.findViewById(R.id.ajz);
        this.f193395h = (LinearLayout) this.f193392e.findViewById(R.id.as2);
        ViewGroup.LayoutParams layoutParams = this.f193393f.getLayoutParams();
        layoutParams.height = (int) (is4.a.f(getContext(), R.dimen.ao) * is4.a.A(getContext()));
        this.f193393f.setLayoutParams(layoutParams);
        this.f193392e.setOnClickListener(new k0(this));
        this.f193393f.setOnTouchListener(new l0(this));
        MaskLayout maskLayout = (MaskLayout) this.f193393f.findViewById(R.id.ajy);
        int i16 = this.f193397m;
        String str = i16 == 0 ? "officialaccounts" : "service_officialaccounts";
        if (((wf1.p) ((rt.b0) bv4.n0.c(rt.b0.class))).Ia(str)) {
            ((wf1.p) ((rt.b0) bv4.n0.c(rt.b0.class))).ga((ImageView) maskLayout.getContentView(), str);
        } else {
            rt.z zVar = (rt.z) bv4.n0.c(rt.z.class);
            ImageView imageView = (ImageView) maskLayout.getContentView();
            ((com.tencent.mm.feature.avatar.w) zVar).getClass();
            com.tencent.mm.pluginsdk.ui.u.a(imageView, str);
        }
        this.f193394g = (TextView) maskLayout.findViewById(R.id.o_u);
        if (i16 == 1) {
            ((TextView) this.f193392e.findViewById(R.id.sik)).setText(getContext().getString(R.string.mdy));
        }
    }

    public void b(boolean z16) {
        setStatus(z16);
    }

    public void c(boolean z16) {
        View view = this.f193393f;
        if (view == null || this.f193395h == null) {
            return;
        }
        Context context = this.f193391d;
        if (!z16) {
            view.setBackground(null);
            this.f193395h.setBackground(lk.d(context, R.attr.gp));
        } else {
            int paddingLeft = view.getPaddingLeft();
            this.f193393f.setBackground(lk.d(context, R.attr.gp));
            this.f193393f.setPadding(paddingLeft, 0, 0, 0);
            this.f193395h.setBackground(null);
        }
    }

    public void setVisible(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizContactEntranceView", "setVisible visible = %s, isEntranceShow = %s", Boolean.valueOf(z16), Boolean.valueOf(this.f193396i));
        View view = this.f193392e;
        int i16 = (z16 && this.f193396i) ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/contact/BizContactEntranceView", "setVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/contact/BizContactEntranceView", "setVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public BizContactEntranceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f193392e = null;
        this.f193396i = true;
        this.f193397m = 251658241;
        this.f193391d = context;
        a();
        setStatus(true);
    }

    public BizContactEntranceView(Context context, int i16) {
        super(context);
        this.f193392e = null;
        this.f193396i = true;
        this.f193397m = 251658241;
        this.f193391d = context;
        this.f193397m = i16;
        a();
        setStatus(true);
    }
}
