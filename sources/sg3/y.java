package sg3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.p1;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.LinkedList;
import wq4.sk0;

/* loaded from: classes7.dex */
public class y extends BaseAdapter {

    /* renamed from: e, reason: collision with root package name */
    public final Context f356052e;

    /* renamed from: f, reason: collision with root package name */
    public final Animation f356053f;

    /* renamed from: g, reason: collision with root package name */
    public final Animation f356054g;

    /* renamed from: h, reason: collision with root package name */
    public final Animation f356055h;

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f356051d = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f356056i = new HashMap();

    public y(Context context) throws Resources.NotFoundException {
        this.f356052e = context;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.f34568k);
        this.f356053f = animationLoadAnimation;
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, R.anim.f34568k);
        this.f356055h = animationLoadAnimation2;
        Animation animationLoadAnimation3 = AnimationUtils.loadAnimation(context, R.anim.f34569l);
        this.f356054g = animationLoadAnimation3;
        animationLoadAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
        animationLoadAnimation2.setInterpolator(new AccelerateInterpolator());
        animationLoadAnimation3.setInterpolator(new AccelerateDecelerateInterpolator());
        animationLoadAnimation.setDuration(300L);
        animationLoadAnimation2.setDuration(1000L);
        animationLoadAnimation3.setDuration(1000L);
    }

    public void a(LinkedList linkedList) {
        this.f356051d = linkedList;
        if (linkedList != null && linkedList.size() > 0) {
            int size = this.f356051d.size();
            for (int i16 = 0; i16 < size; i16++) {
                sk0 sk0Var = (sk0) this.f356051d.get(i16);
                String str = sk0Var == null ? "" : x8.K0(sk0Var.f409943d) ? sk0Var.f409944e : sk0Var.f409943d;
                HashMap map = this.f356056i;
                if (!map.containsKey(str)) {
                    map.put(str, Boolean.FALSE);
                }
            }
        }
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        LinkedList linkedList = this.f356051d;
        if (linkedList == null) {
            return 1;
        }
        return 1 + linkedList.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        LinkedList linkedList = this.f356051d;
        if (linkedList != null && i16 < linkedList.size()) {
            return this.f356051d.get(i16);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        x xVar;
        if (view == null || view.getTag() == null) {
            view = LayoutInflater.from(this.f356052e).inflate(R.layout.aar, (ViewGroup) null);
            xVar = new x(this, view);
            view.setTag(xVar);
        } else {
            xVar = (x) view.getTag();
        }
        sk0 sk0Var = (sk0) getItem(i16);
        if (sk0Var != null) {
            if (x8.K0(sk0Var.f409945f)) {
                xVar.f356050b.setText(sk0Var.f409943d);
            } else {
                xVar.f356050b.setText(sk0Var.f409945f);
            }
            if (x8.K0(sk0Var.f409943d)) {
                ImageView imageView = xVar.f356049a;
                String str = sk0Var.f409944e;
                p1 p1Var = qg3.f.f336919a;
                Drawable drawable = imageView.getDrawable();
                qg3.g gVar = (drawable == null || !(drawable instanceof qg3.g)) ? new qg3.g(str, null) : (qg3.g) drawable;
                gVar.a(str);
                imageView.setImageDrawable(gVar);
            } else {
                ImageView imageView2 = xVar.f356049a;
                String str2 = sk0Var.f409943d;
                p1 p1Var2 = qg3.f.f336919a;
                Drawable drawable2 = imageView2.getDrawable();
                qg3.g gVar2 = (drawable2 == null || !(drawable2 instanceof qg3.g)) ? new qg3.g(str2, null) : (qg3.g) drawable2;
                gVar2.a(str2);
                imageView2.setImageDrawable(gVar2);
            }
            String str3 = x8.K0(sk0Var.f409943d) ? sk0Var.f409944e : sk0Var.f409943d;
            view.clearAnimation();
            HashMap map = this.f356056i;
            if (map.containsKey(str3) && !((Boolean) map.get(str3)).booleanValue()) {
                view.startAnimation(this.f356053f);
                map.put(str3, Boolean.TRUE);
            }
        }
        if (i16 + 1 == getCount()) {
            xVar.f356050b.setText("");
            xVar.f356049a.setImageResource(R.drawable.f37531bu3);
            v vVar = new v(this, view);
            Animation animation = this.f356055h;
            animation.setAnimationListener(vVar);
            this.f356054g.setAnimationListener(new w(this, view));
            view.startAnimation(animation);
        }
        return view;
    }
}
