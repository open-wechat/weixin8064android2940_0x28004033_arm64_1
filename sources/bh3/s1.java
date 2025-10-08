package bh3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.plugin.qqmail.ui.ComposeUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class s1 implements com.tencent.mm.modelbase.u0, CdnLogic.UploadCallback {

    /* renamed from: d */
    public final ComposeUI f16105d;

    /* renamed from: e */
    public final ViewGroup f16106e;

    /* renamed from: f */
    public final TextView f16107f;

    /* renamed from: g */
    public final ImageView f16108g;

    /* renamed from: h */
    public final Map f16109h = new HashMap();

    /* renamed from: i */
    public final Map f16110i = new HashMap();

    /* renamed from: m */
    public final Map f16111m = new HashMap();

    /* renamed from: n */
    public r1 f16112n = null;

    /* renamed from: o */
    public final View.OnClickListener f16113o;

    public s1(ComposeUI composeUI, TextView textView, ImageView imageView, ViewGroup viewGroup) {
        this.f16113o = null;
        this.f16105d = composeUI;
        this.f16106e = viewGroup;
        this.f16113o = null;
        this.f16107f = textView;
        this.f16108g = imageView;
        b();
        rg0.j1.n().f345592b.a(11665, this);
    }

    public void a() {
        Map map = this.f16109h;
        Iterator it = ((HashMap) map).keySet().iterator();
        while (it.hasNext()) {
            xg3.v0 v0Var = (xg3.v0) ((HashMap) map).get((String) it.next());
            if (v0Var.f423526g != 2) {
                Map map2 = this.f16110i;
                zg3.a aVar = (zg3.a) ((HashMap) map2).get(v0Var.f423523d);
                if (aVar != null) {
                    rg0.j1.n().f345592b.d(aVar);
                    v0Var.f423526g = 3;
                    g(v0Var);
                    ((HashMap) map2).remove(v0Var.f423523d);
                }
            }
        }
    }

    public void b() {
        Map map = this.f16109h;
        int size = map.size();
        ImageView imageView = this.f16108g;
        TextView textView = this.f16107f;
        ComposeUI composeUI = this.f16105d;
        ViewGroup viewGroup = this.f16106e;
        if (size == 0) {
            textView.setText(composeUI.getString(R.string.hjt) + " " + composeUI.getString(R.string.hjw));
            imageView.setImageResource(R.raw.qqmail_attach_icon_normal);
            View view = (View) viewGroup.getParent();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/qqmail/ui/FileUploadHelper", "changeSummary", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/qqmail/ui/FileUploadHelper", "changeSummary", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            textView.setText(composeUI.getString(R.string.hjt) + composeUI.getResources().getQuantityString(R.plurals.a0, map.size(), Integer.valueOf(map.size()), x8.e0(d())));
            imageView.setImageResource(R.raw.qqmail_attach_icon_pressed);
            View view2 = (View) viewGroup.getParent();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/qqmail/ui/FileUploadHelper", "changeSummary", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/qqmail/ui/FileUploadHelper", "changeSummary", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            if (childCount == 1) {
                viewGroup.getChildAt(i16).setBackgroundResource(R.drawable.an8);
            } else if (i16 == 0) {
                viewGroup.getChildAt(i16).setBackgroundResource(R.drawable.an9);
            } else if (i16 <= 0 || i16 >= childCount - 1) {
                viewGroup.getChildAt(i16).setBackgroundResource(R.drawable.ana);
            } else {
                viewGroup.getChildAt(i16).setBackgroundResource(R.drawable.an_);
            }
        }
    }

    public final long c(String str) throws Throwable {
        try {
            r6 r6Var = new r6(z7.a(str));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mail.FileUploadHelper", "doNormalUpload %s", str, r6Var.getName());
            byte[] bArrO = w6.O(str, 0, (int) r6Var.z());
            zg3.a aVar = new zg3.a(str, (int) r6Var.z(), rj.r.a(MessageDigest.getInstance(AndroidUtilsLight.DIGEST_ALGORITHM_SHA1).digest(bArrO)), com.tencent.mm.sdk.platformtools.z2.b(bArrO));
            rg0.j1.d().g(aVar);
            ((HashMap) this.f16110i).put(str, aVar);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Mail.FileUploadHelper", e16, "", new Object[0]);
        }
        return System.currentTimeMillis();
    }

    public int d() {
        Map map = this.f16109h;
        Iterator it = map.keySet().iterator();
        int i16 = 0;
        while (it.hasNext()) {
            i16 = (int) (i16 + ((xg3.v0) map.get((String) it.next())).f423525f);
        }
        return i16;
    }

    public LinkedList e() {
        LinkedList linkedList = new LinkedList();
        Map map = this.f16109h;
        Iterator it = ((HashMap) map).keySet().iterator();
        while (it.hasNext()) {
            linkedList.add((xg3.v0) ((HashMap) map).get((String) it.next()));
        }
        return linkedList;
    }

    public boolean f() {
        Map map = this.f16109h;
        Iterator it = ((HashMap) map).keySet().iterator();
        while (it.hasNext()) {
            int i16 = ((xg3.v0) ((HashMap) map).get((String) it.next())).f423526g;
            if (i16 != 2 && i16 != 3) {
                return false;
            }
        }
        return true;
    }

    public final void g(xg3.v0 v0Var) {
        LinearLayout linearLayout = (LinearLayout) this.f16106e.findViewById(Math.abs(v0Var.f423523d.hashCode() / 2));
        if (linearLayout == null) {
            return;
        }
        q1 q1Var = (q1) linearLayout.getTag();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mail.FileUploadHelper", "show upload status %d", Integer.valueOf(v0Var.f423526g));
        int i16 = v0Var.f423526g;
        ComposeUI composeUI = this.f16105d;
        if (i16 == 0 || i16 == 1) {
            q1Var.f16086a.setTextColor(composeUI.getResources().getColor(R.color.a0c));
            q1Var.f16087b.setVisibility(0);
            q1Var.f16088c.setVisibility(8);
            q1Var.f16089d.setVisibility(8);
            q1Var.f16090e.setVisibility(0);
            return;
        }
        if (i16 == 2) {
            q1Var.f16086a.setTextColor(composeUI.getResources().getColor(R.color.a0c));
            q1Var.f16087b.setVisibility(8);
            q1Var.f16088c.setVisibility(8);
            q1Var.f16089d.setVisibility(8);
            q1Var.f16090e.setVisibility(0);
            return;
        }
        if (i16 != 3) {
            return;
        }
        q1Var.f16086a.setTextColor(is4.a.d(composeUI, R.color.vm));
        q1Var.f16087b.setVisibility(8);
        q1Var.f16088c.setVisibility(0);
        q1Var.f16089d.setVisibility(0);
        q1Var.f16090e.setVisibility(0);
    }

    public void h(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            xg3.v0 v0Var = (xg3.v0) it.next();
            ((HashMap) this.f16109h).put(v0Var.f423523d, v0Var);
            i(v0Var);
        }
    }

    public final void i(xg3.v0 v0Var) {
        LinearLayout linearLayout = (LinearLayout) ((ViewGroup) View.inflate(this.f16105d, R.layout.cbf, null)).findViewById(R.id.kxx);
        ImageView imageView = (ImageView) linearLayout.findViewById(R.id.kxw);
        TextView textView = (TextView) linearLayout.findViewById(R.id.kxy);
        TextView textView2 = (TextView) linearLayout.findViewById(R.id.ky0);
        ProgressBar progressBar = (ProgressBar) linearLayout.findViewById(R.id.ky1);
        TextView textView3 = (TextView) linearLayout.findViewById(R.id.ky2);
        ImageView imageView2 = (ImageView) linearLayout.findViewById(R.id.kxz);
        ImageView imageView3 = (ImageView) linearLayout.findViewById(R.id.kxv);
        ((ViewGroup) linearLayout.getParent()).removeView(linearLayout);
        imageView.setImageResource(qo4.w.b(v0Var.f423524e));
        textView.setText(v0Var.f423524e);
        textView2.setText(x8.e0(v0Var.f423525f));
        q1 q1Var = new q1(this, null);
        q1Var.f16086a = textView;
        q1Var.f16087b = progressBar;
        q1Var.f16088c = textView3;
        q1Var.f16089d = imageView2;
        q1Var.f16090e = imageView3;
        linearLayout.setTag(q1Var);
        linearLayout.setId(Math.abs(v0Var.f423523d.hashCode() / 2));
        View.OnClickListener onClickListener = this.f16113o;
        if (onClickListener != null) {
            linearLayout.setOnClickListener(onClickListener);
        }
        ViewGroup viewGroup = this.f16106e;
        viewGroup.addView(linearLayout);
        b();
        linearLayout.setOnClickListener(new k1(this, imageView2));
        imageView2.setOnClickListener(new l1(this, v0Var));
        imageView3.setOnClickListener(new n1(this, v0Var, linearLayout));
        viewGroup.post(new o1(this, v0Var));
        if (v0Var.f423526g == 0) {
            v0Var.f423527h = c(v0Var.f423523d);
        }
    }

    @Override // com.tencent.mars.cdn.CdnLogic.UploadCallback
    public void onC2CUploadCompleted(String str, CdnLogic.C2CUploadResult c2CUploadResult) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mail.FileUploadHelper", "onC2CUploadCompleted %s", str);
        Map map = this.f16111m;
        if (((HashMap) map).containsKey(str)) {
            com.tencent.mm.sdk.platformtools.x3.h(new p1(this, (xg3.v0) ((HashMap) this.f16109h).get(((HashMap) map).get(str)), c2CUploadResult));
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var.getType() == 11665) {
            zg3.a aVar = (zg3.a) n1Var;
            Integer numValueOf = Integer.valueOf(i16);
            Integer numValueOf2 = Integer.valueOf(i17);
            String str2 = aVar.f444700f;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mail.FileUploadHelper", "errType %d, errCode %d, errMsg %s, filePath %s", numValueOf, numValueOf2, str, str2);
            xg3.v0 v0Var = (xg3.v0) ((HashMap) this.f16109h).get(str2);
            ((HashMap) this.f16110i).remove(str2);
            if (v0Var != null) {
                if (i16 != 0 || i17 != 0) {
                    v0Var.f423526g = 3;
                    g(v0Var);
                    return;
                }
                CdnLogic.C2CUploadRequest c2CUploadRequest = new CdnLogic.C2CUploadRequest();
                c2CUploadRequest.fileKey = aVar.f444701g;
                c2CUploadRequest.setFilePath2(str2);
                com.tencent.mm.modelbase.o oVar = aVar.f444698d;
                com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
                c2CUploadRequest.forwardFileid = ((xg3.b1) fVar).f423407g;
                c2CUploadRequest.host = ((xg3.b1) fVar).f423406f;
                ((HashMap) this.f16111m).put(c2CUploadRequest.fileKey, str2);
                v0Var.f423526g = 1;
                v0Var.f423528i = ((xg3.b1) oVar.f66621b.f66604a).f423404d;
                g(v0Var);
                CdnLogic.startFtnUpload(c2CUploadRequest, this);
            }
        }
    }

    @Override // com.tencent.mars.cdn.CdnLogic.UploadCallback
    public void onUploadProgressChanged(String str, long j16, long j17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mail.FileUploadHelper", "onUploadProgressChanged fileKey:%s finish:%d total:%d", str, Long.valueOf(j16), Long.valueOf(j17));
    }
}
