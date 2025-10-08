package androidx.preference;

import android.R;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.h3;

/* loaded from: classes12.dex */
public class f0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final SparseArray f7488d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f7489e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f7490f;

    public f0(View view) {
        super(view);
        SparseArray sparseArray = new SparseArray(4);
        this.f7488d = sparseArray;
        sparseArray.put(R.id.title, view.findViewById(R.id.title));
        sparseArray.put(R.id.summary, view.findViewById(R.id.summary));
        sparseArray.put(R.id.icon, view.findViewById(R.id.icon));
        sparseArray.put(com.tencent.mm.R.id.h6w, view.findViewById(com.tencent.mm.R.id.h6w));
        sparseArray.put(R.id.icon_frame, view.findViewById(R.id.icon_frame));
    }

    public View h(int i16) {
        SparseArray sparseArray = this.f7488d;
        View view = (View) sparseArray.get(i16);
        if (view != null) {
            return view;
        }
        View viewFindViewById = this.itemView.findViewById(i16);
        if (viewFindViewById != null) {
            sparseArray.put(i16, viewFindViewById);
        }
        return viewFindViewById;
    }
}
