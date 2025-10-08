package tj2;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import b32.k1;
import b32.s1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderMultiPhotoLayout;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.tools.w3;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.dialog.r3;
import dz0.w6;
import fk2.k2;
import im2.u0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import rd5.t0;
import tw4.e1;
import wk5.i0;

/* loaded from: classes3.dex */
public final class l extends UIComponent implements w3, u0, k1 {

    /* renamed from: d */
    public hp2.o f365018d;

    /* renamed from: e */
    public String f365019e;

    /* renamed from: f */
    public s1 f365020f;

    /* renamed from: g */
    public r3 f365021g;

    /* renamed from: h */
    public a0 f365022h;

    /* renamed from: i */
    public d f365023i;

    /* renamed from: m */
    public d0 f365024m;

    /* renamed from: n */
    public JSONObject f365025n;

    /* renamed from: o */
    public ViewGroup f365026o;

    /* renamed from: p */
    public boolean f365027p;

    /* renamed from: q */
    public int f365028q;

    /* renamed from: r */
    public String f365029r;

    /* renamed from: s */
    public final oh5.g f365030s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f365019e = "";
        this.f365029r = "";
        this.f365030s = oh5.h.a(new k(activity));
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void B3(tj2.l r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tj2.l.B3(tj2.l):void");
    }

    public final hp2.o C3() {
        hp2.o oVar = this.f365018d;
        if (oVar != null) {
            return oVar;
        }
        kotlin.jvm.internal.o.o("postDataManager");
        throw null;
    }

    public final TextView D3() {
        return (TextView) ((oh5.n) this.f365030s).getValue();
    }

    public final void E3() {
        r3 r3Var = this.f365021g;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        this.f365021g = null;
    }

    public final void F3() throws Resources.NotFoundException {
        r3 r3Var = this.f365021g;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        r3 r3VarP = e1.P(getActivity(), "", getString(R.string.ez1), true, false, null);
        this.f365021g = r3VarP;
        if (r3VarP != null) {
            r3VarP.show();
        }
    }

    public final void G3(ArrayList arrayList, ArrayList arrayList2, String str) {
        if (arrayList == null || arrayList.isEmpty()) {
            if (arrayList2 == null || arrayList2.isEmpty()) {
                C3().f264204e = 1;
                C3().f264202c.putStringArrayList("image_file_list", null);
                C3().f264202c.putStringArrayList("video_file_list", null);
            } else {
                if (C3().f264205f == null) {
                    C3().f264205f = new ArrayList();
                    ArrayList arrayList3 = C3().f264209j;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    }
                }
                ArrayList arrayList4 = C3().f264205f;
                if (arrayList4 != null) {
                    arrayList4.addAll(arrayList2);
                }
                C3().f264204e = 2;
            }
        } else {
            C3().f264205f = new ArrayList();
            ArrayList arrayList5 = C3().f264205f;
            if (arrayList5 != null) {
                arrayList5.addAll(arrayList);
            }
            C3().f264204e = 4;
            ArrayList arrayList6 = C3().f264209j;
            if (arrayList6 != null) {
                arrayList6.clear();
            }
            if (str != null && C3().f264209j == null) {
                C3().f264209j = new ArrayList();
                ArrayList arrayList7 = C3().f264209j;
                if (arrayList7 != null) {
                    arrayList7.add(str);
                }
            }
        }
        C3().q();
        a0 a0Var = this.f365022h;
        if (a0Var != null) {
            m2.j("PostMediaWidget", "refresh thumbLocalUrl", null);
            Bundle bundle = a0Var.A;
            a0Var.f364974m = bundle != null ? bundle.getStringArrayList("video_file_list") : null;
            Bundle bundle2 = a0Var.A;
            String string = bundle2 != null ? bundle2.getString("VIDEO_COVER_URL") : null;
            if (string == null) {
                string = "";
            }
            a0Var.f364975n = string;
            Bundle bundle3 = a0Var.A;
            String string2 = bundle3 != null ? bundle3.getString("VIDEO_FULL_COVER_URL") : null;
            a0Var.f364976o = string2 != null ? string2 : "";
            Bundle bundle4 = a0Var.A;
            a0Var.f364977p = bundle4 != null ? bundle4.getInt("VIDEO_COVER_QUALITY", 0) : 0;
            Bundle bundle5 = a0Var.A;
            a0Var.f364979r = bundle5 != null ? bundle5.getStringArrayList("image_file_list") : null;
            Bundle bundle6 = a0Var.A;
            a0Var.f364983v = bundle6 != null ? bundle6.getIntegerArrayList("image_quality_list") : null;
            Bundle bundle7 = a0Var.A;
            a0Var.f364981t = bundle7 != null ? bundle7.getStringArrayList("half_image_file_list") : null;
            Bundle bundle8 = a0Var.A;
            a0Var.f364984w = bundle8 != null ? bundle8.getParcelableArrayList("HALF_RECT_LIST") : null;
            ArrayList arrayList8 = a0Var.f364979r;
            if (arrayList8 != null) {
            }
            a0Var.f364987z.clear();
            ArrayList arrayList9 = a0Var.f364974m;
            if (!(arrayList9 == null || arrayList9.isEmpty())) {
                ArrayList arrayList10 = a0Var.f364974m;
                kotlin.jvm.internal.o.d(arrayList10);
                Iterator it = arrayList10.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    ArrayList arrayList11 = a0Var.f364987z;
                    n nVar = new n();
                    kotlin.jvm.internal.o.d(str2);
                    nVar.f365034g = str2;
                    nVar.f365031d = true;
                    arrayList11.add(nVar);
                }
                a0Var.f364987z.add(new m());
                FinderMultiPhotoLayout finderMultiPhotoLayout = a0Var.f364971g;
                if (finderMultiPhotoLayout == null) {
                    kotlin.jvm.internal.o.o("photoGridView");
                    throw null;
                }
                finderMultiPhotoLayout.setVisibility(8);
                ViewGroup viewGroup = a0Var.f364972h;
                if (viewGroup == null) {
                    kotlin.jvm.internal.o.o("videoCoverView");
                    throw null;
                }
                viewGroup.setVisibility(0);
                ViewGroup viewGroup2 = a0Var.f364972h;
                if (viewGroup2 == null) {
                    kotlin.jvm.internal.o.o("videoCoverView");
                    throw null;
                }
                viewGroup2.setOnClickListener(new u(a0Var));
                ah0.v.N("Finder_Post_Create_Video_Thumb", new w(a0Var));
                return;
            }
            ArrayList arrayList12 = a0Var.f364979r;
            if (arrayList12 == null || arrayList12.size() <= 0) {
                a0Var.f364987z.add(new m());
                ViewGroup viewGroup3 = a0Var.f364972h;
                if (viewGroup3 == null) {
                    kotlin.jvm.internal.o.o("videoCoverView");
                    throw null;
                }
                viewGroup3.setVisibility(8);
                FinderMultiPhotoLayout finderMultiPhotoLayout2 = a0Var.f364971g;
                if (finderMultiPhotoLayout2 == null) {
                    kotlin.jvm.internal.o.o("photoGridView");
                    throw null;
                }
                finderMultiPhotoLayout2.setVisibility(0);
                FinderMultiPhotoLayout finderMultiPhotoLayout3 = a0Var.f364971g;
                if (finderMultiPhotoLayout3 == null) {
                    kotlin.jvm.internal.o.o("photoGridView");
                    throw null;
                }
                finderMultiPhotoLayout3.b(a0Var.f364987z.size());
                a0Var.e();
                return;
            }
            ArrayList arrayList13 = a0Var.f364979r;
            kotlin.jvm.internal.o.d(arrayList13);
            Iterator it5 = arrayList13.iterator();
            while (it5.hasNext()) {
                String str3 = (String) it5.next();
                ArrayList arrayList14 = a0Var.f364987z;
                n nVar2 = new n();
                kotlin.jvm.internal.o.d(str3);
                nVar2.f365034g = str3;
                nVar2.f365031d = false;
                arrayList14.add(nVar2);
            }
            a0Var.f364987z.add(new m());
            ViewGroup viewGroup4 = a0Var.f364972h;
            if (viewGroup4 == null) {
                kotlin.jvm.internal.o.o("videoCoverView");
                throw null;
            }
            viewGroup4.setVisibility(8);
            FinderMultiPhotoLayout finderMultiPhotoLayout4 = a0Var.f364971g;
            if (finderMultiPhotoLayout4 == null) {
                kotlin.jvm.internal.o.o("photoGridView");
                throw null;
            }
            finderMultiPhotoLayout4.setVisibility(0);
            ((t0) t0.f344539d).h(new r(a0Var), "Finder_Post_Question_Create_Image_Thumb");
            a0Var.e();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.dca;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (intent == null) {
            return;
        }
        if ((i16 == 4387 || i16 == 4388) && i17 == -1) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("key_select_video_list");
            ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("key_select_image_list");
            if (stringArrayListExtra != null) {
                Iterator<String> it = stringArrayListExtra.iterator();
                while (it.hasNext()) {
                    m2.j("Finder.QAPostMainUIC", "video %s", it.next());
                }
            }
            if (stringArrayListExtra2 != null) {
                Iterator<String> it5 = stringArrayListExtra2.iterator();
                while (it5.hasNext()) {
                    m2.j("Finder.QAPostMainUIC", "image %s", it5.next());
                }
            }
            G3(stringArrayListExtra, stringArrayListExtra2, intent.getStringExtra("video_thumb_path"));
        }
        if (i16 == 8485 && i17 == -1) {
            ArrayList<String> stringArrayListExtra3 = intent.getStringArrayListExtra("sns_gallery_temp_paths");
            a0 a0Var = this.f365022h;
            if (a0Var != null && a0Var.d() == 4) {
                C3().f264205f = new ArrayList();
                G3(stringArrayListExtra3, null, null);
            } else {
                a0 a0Var2 = this.f365022h;
                if (a0Var2 != null && a0Var2.d() == 2) {
                    C3().f264205f = new ArrayList();
                    G3(null, stringArrayListExtra3, null);
                }
            }
        }
        if (i16 == 8485 && i17 == -1 && intent.getBooleanExtra("key_is_delete", false)) {
            C3().f264205f = new ArrayList();
            G3(null, null, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws JSONException {
        String flowId;
        JSONObject jSONObject;
        this.f365018d = new hp2.o(getIntent());
        C3().f264202c.putInt("KEY_POST_OBJECT_TYPE", 6);
        getIntent().getBooleanExtra("KEY_FINDER_MEMBER_VIDEO", false);
        C3().f264204e = 1;
        this.f365028q = getIntent().getIntExtra("key_member_qa_type", 0);
        String stringExtra = getIntent().getStringExtra("key_author_finder_name");
        String str = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f365029r = stringExtra;
        String strE = np2.c.e(getActivity());
        this.f365019e = strE;
        if (!x8.K0(strE)) {
            this.f365020f = b32.h.f11556a.b(this.f365019e);
        }
        View viewFindViewById = findViewById(R.id.l0s);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f365026o = (ViewGroup) viewFindViewById;
        boolean[] zArr = {false};
        D3().setOnTouchListener(new i(zArr));
        D3().setOnClickListener(new j(zArr, this));
        d dVar = new d(getActivity());
        Intent intent = getIntent();
        hp2.o oVarC3 = C3();
        kotlin.jvm.internal.o.g(intent, "intent");
        Bundle postData = oVarC3.f264202c;
        kotlin.jvm.internal.o.g(postData, "postData");
        String strJ = intent.getIntExtra("key_member_qa_type", 0) == 3 ? a3.j(R.string.lep) : "";
        Activity activity = dVar.f364994d;
        View viewFindViewById2 = activity.findViewById(R.id.l09);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        dVar.f364995e = (MMEditText) viewFindViewById2;
        View viewFindViewById3 = activity.findViewById(R.id.o5h);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        dVar.f364996f = (TextView) viewFindViewById3;
        dVar.b().setHint(strJ);
        dVar.c().setText("");
        dVar.c().setVisibility(8);
        c cVar = new c(dVar);
        dVar.a();
        dVar.b().addTextChangedListener(cVar);
        this.f365023i = dVar;
        d0 d0Var = new d0(getActivity());
        Intent intent2 = getIntent();
        hp2.o oVarC32 = C3();
        kotlin.jvm.internal.o.g(intent2, "intent");
        Bundle postData2 = oVarC32.f264202c;
        kotlin.jvm.internal.o.g(postData2, "postData");
        d0Var.f365001e = intent2.getIntExtra("key_member_qa_type", 0);
        Activity activity2 = d0Var.f365000d;
        boolean z16 = (np2.c.e(activity2).length() > 0) && kotlin.jvm.internal.o.b(intent2.getStringExtra("key_author_finder_name"), np2.c.e(activity2));
        d0Var.f365007n = z16;
        if (z16) {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            d0Var.f365008o = 1;
        }
        View viewFindViewById4 = activity2.findViewById(R.id.pwe);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        d0Var.f365002f = viewFindViewById4;
        View viewFindViewById5 = activity2.findViewById(R.id.pwf);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        d0Var.f365003g = (ImageView) viewFindViewById5;
        View viewFindViewById6 = activity2.findViewById(R.id.pwh);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        d0Var.f365004h = (TextView) viewFindViewById6;
        View viewFindViewById7 = activity2.findViewById(R.id.q1o);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        d0Var.f365005i = viewFindViewById7;
        View viewFindViewById8 = activity2.findViewById(R.id.pwg);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        d0Var.f365006m = viewFindViewById8;
        if (d0Var.f365001e != 3 || d0Var.f365007n) {
            View view = d0Var.f365002f;
            if (view == null) {
                kotlin.jvm.internal.o.o("rootView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/question/QASwitchSceneWidget", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/question/QASwitchSceneWidget", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view2 = d0Var.f365002f;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("rootView");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/question/QASwitchSceneWidget", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/question/QASwitchSceneWidget", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if ((!((w6) ((f5) n0.c(f5.class))).Ie() || d0Var.f365001e == 2 || d0Var.f365007n) ? false : true) {
            View view3 = d0Var.f365005i;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("switchSceneBtn");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/question/QASwitchSceneWidget", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/question/QASwitchSceneWidget", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = d0Var.f365005i;
            if (view4 == null) {
                kotlin.jvm.internal.o.o("switchSceneBtn");
                throw null;
            }
            view4.setOnClickListener(new b0(d0Var));
        } else {
            View view5 = d0Var.f365005i;
            if (view5 == null) {
                kotlin.jvm.internal.o.o("switchSceneBtn");
                throw null;
            }
            view5.setOnClickListener(c0.f364993d);
            View view6 = d0Var.f365005i;
            if (view6 == null) {
                kotlin.jvm.internal.o.o("switchSceneBtn");
                throw null;
            }
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view6, arrayList4.toArray(), "com/tencent/mm/plugin/finder/question/QASwitchSceneWidget", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/finder/question/QASwitchSceneWidget", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        d0Var.a();
        this.f365024m = d0Var;
        ViewGroup viewGroup = this.f365026o;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("mediaViewContainer");
            throw null;
        }
        viewGroup.removeAllViews();
        Activity context = getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        a0 a0Var = new a0((MMActivity) context, C3());
        this.f365022h = a0Var;
        Bundle data = C3().f264202c;
        kotlin.jvm.internal.o.g(data, "data");
        a0Var.A = data;
        View viewB = a0Var.b();
        ViewGroup viewGroup2 = this.f365026o;
        if (viewGroup2 == null) {
            kotlin.jvm.internal.o.o("mediaViewContainer");
            throw null;
        }
        viewGroup2.addView(viewB);
        ViewGroup viewGroup3 = this.f365026o;
        if (viewGroup3 == null) {
            kotlin.jvm.internal.o.o("mediaViewContainer");
            throw null;
        }
        viewGroup3.setOnClickListener(null);
        System.currentTimeMillis();
        this.f365025n = new JSONObject();
        long longExtra = getIntent().getLongExtra("key_ref_feed_id", 0L);
        if (longExtra != 0 && (jSONObject = this.f365025n) != null) {
            jSONObject.put("feedid", ah0.v.t(longExtra));
        }
        String stringExtra2 = getIntent().getStringExtra("key_jump_id");
        if (stringExtra2 != null) {
            i0.r(stringExtra2, ",", ";", false);
        }
        hk2.b bVar = hk2.b.f262407a;
        FinderFeedReportObject finderFeedReportObject = k2.f230403b;
        if (finderFeedReportObject != null && (flowId = finderFeedReportObject.getFlowId()) != null) {
            str = flowId;
        }
        bVar.b(str, hk2.c.f262412e);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        E3();
    }

    @Override // im2.u0
    public void onPostErr(long j16, boolean z16) {
    }

    @Override // im2.u0
    public void onPostFakeOk(long j16) {
    }

    @Override // im2.u0
    public void onPostNotify(long j16, boolean z16) {
    }

    @Override // im2.u0
    public void onPostOk(long j16, long j17) {
    }

    @Override // im2.u0
    public void onPostStart(long j16) {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        super.onStart();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
    }
}
