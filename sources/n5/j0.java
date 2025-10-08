package n5;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class j0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f308802a;

    /* renamed from: b, reason: collision with root package name */
    public final int f308803b;

    /* renamed from: c, reason: collision with root package name */
    public final ViewGroup f308804c;

    /* renamed from: d, reason: collision with root package name */
    public final View f308805d;

    /* renamed from: e, reason: collision with root package name */
    public Runnable f308806e;

    /* renamed from: f, reason: collision with root package name */
    public Runnable f308807f;

    public j0(ViewGroup viewGroup, int i16, Context context) {
        this.f308803b = -1;
        this.f308802a = context;
        this.f308804c = viewGroup;
        this.f308803b = i16;
    }

    public static j0 b(ViewGroup viewGroup, int i16, Context context) {
        SparseArray sparseArray = (SparseArray) viewGroup.getTag(R.id.oj8);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            viewGroup.setTag(R.id.oj8, sparseArray);
        }
        j0 j0Var = (j0) sparseArray.get(i16);
        if (j0Var != null) {
            return j0Var;
        }
        j0 j0Var2 = new j0(viewGroup, i16, context);
        sparseArray.put(i16, j0Var2);
        return j0Var2;
    }

    public void a() {
        View view = this.f308805d;
        ViewGroup viewGroup = this.f308804c;
        int i16 = this.f308803b;
        if (i16 > 0 || view != null) {
            viewGroup.removeAllViews();
            if (i16 > 0) {
                LayoutInflater.from(this.f308802a).inflate(i16, viewGroup);
            } else {
                viewGroup.addView(view);
            }
        }
        Runnable runnable = this.f308806e;
        if (runnable != null) {
            runnable.run();
        }
        viewGroup.setTag(R.id.f43569oj2, this);
    }

    public j0(ViewGroup viewGroup, View view) {
        this.f308803b = -1;
        this.f308804c = viewGroup;
        this.f308805d = view;
    }
}
