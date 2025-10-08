package androidx.fragment.app;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public class ListFragment extends HellAndroidXFragment {

    /* renamed from: d, reason: collision with root package name */
    public final Handler f6916d = new Handler();

    /* renamed from: e, reason: collision with root package name */
    public final Runnable f6917e = new d3(this);

    /* renamed from: f, reason: collision with root package name */
    public final AdapterView.OnItemClickListener f6918f = new e3(this);

    /* renamed from: g, reason: collision with root package name */
    public ListAdapter f6919g;

    /* renamed from: h, reason: collision with root package name */
    public ListView f6920h;

    /* renamed from: i, reason: collision with root package name */
    public View f6921i;

    /* renamed from: m, reason: collision with root package name */
    public View f6922m;

    /* renamed from: n, reason: collision with root package name */
    public View f6923n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f6924o;

    public final void N() {
        if (this.f6920h != null) {
            return;
        }
        View view = getView();
        if (view == null) {
            throw new IllegalStateException("Content view not yet created");
        }
        if (view instanceof ListView) {
            this.f6920h = (ListView) view;
        } else {
            TextView textView = (TextView) view.findViewById(16711681);
            if (textView == null) {
                this.f6921i = view.findViewById(R.id.empty);
            } else {
                textView.setVisibility(8);
            }
            this.f6922m = view.findViewById(16711682);
            this.f6923n = view.findViewById(16711683);
            View viewFindViewById = view.findViewById(R.id.list);
            if (!(viewFindViewById instanceof ListView)) {
                if (viewFindViewById != null) {
                    throw new RuntimeException("Content has view with id attribute 'android.R.id.list' that is not a ListView class");
                }
                throw new RuntimeException("Your content must have a ListView whose id attribute is 'android.R.id.list'");
            }
            ListView listView = (ListView) viewFindViewById;
            this.f6920h = listView;
            View view2 = this.f6921i;
            if (view2 != null) {
                listView.setEmptyView(view2);
            }
        }
        this.f6924o = true;
        this.f6920h.setOnItemClickListener(this.f6918f);
        ListAdapter listAdapter = this.f6919g;
        if (listAdapter != null) {
            this.f6919g = listAdapter;
            ListView listView2 = this.f6920h;
            if (listView2 != null) {
                listView2.setAdapter(listAdapter);
                if (!this.f6924o) {
                    O(true, requireView().getWindowToken() != null);
                }
            }
        } else if (this.f6922m != null) {
            O(false, false);
        }
        this.f6916d.post(this.f6917e);
    }

    public final void O(boolean z16, boolean z17) {
        N();
        View view = this.f6922m;
        if (view == null) {
            throw new IllegalStateException("Can't be used with a custom content view");
        }
        if (this.f6924o == z16) {
            return;
        }
        this.f6924o = z16;
        if (z16) {
            if (z17) {
                view.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_out));
                this.f6923n.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_in));
            } else {
                view.clearAnimation();
                this.f6923n.clearAnimation();
            }
            View view2 = this.f6922m;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "androidx/fragment/app/ListFragment", "setListShown", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "androidx/fragment/app/ListFragment", "setListShown", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = this.f6923n;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "androidx/fragment/app/ListFragment", "setListShown", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "androidx/fragment/app/ListFragment", "setListShown", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (z17) {
            view.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_in));
            this.f6923n.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_out));
        } else {
            view.clearAnimation();
            this.f6923n.clearAnimation();
        }
        View view4 = this.f6922m;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view4, arrayList3.toArray(), "androidx/fragment/app/ListFragment", "setListShown", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view4, "androidx/fragment/app/ListFragment", "setListShown", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = this.f6923n;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view5, arrayList4.toArray(), "androidx/fragment/app/ListFragment", "setListShown", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view5, "androidx/fragment/app/ListFragment", "setListShown", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context contextRequireContext = requireContext();
        FrameLayout frameLayout = new FrameLayout(contextRequireContext);
        LinearLayout linearLayout = new LinearLayout(contextRequireContext);
        linearLayout.setId(16711682);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        linearLayout.setGravity(17);
        linearLayout.addView(new ProgressBar(contextRequireContext, null, R.attr.progressBarStyleLarge), new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(contextRequireContext);
        frameLayout2.setId(16711683);
        TextView textView = new TextView(contextRequireContext);
        textView.setId(16711681);
        textView.setGravity(17);
        frameLayout2.addView(textView, new FrameLayout.LayoutParams(-1, -1));
        ListView listView = new ListView(contextRequireContext);
        listView.setId(R.id.list);
        listView.setDrawSelectorOnTop(false);
        frameLayout2.addView(listView, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f6916d.removeCallbacks(this.f6917e);
        this.f6920h = null;
        this.f6924o = false;
        this.f6923n = null;
        this.f6922m = null;
        this.f6921i = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        N();
    }
}
