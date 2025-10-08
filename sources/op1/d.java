package op1;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.component.editor.t1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public class d extends l {
    public final int A;

    /* renamed from: z, reason: collision with root package name */
    public final ImageView f321295z;

    public d(View view, vp1.z zVar) {
        super(view, zVar);
        this.A = 0;
        c cVar = new c(this);
        this.f321304f.setVisibility(0);
        this.f321312q.setVisibility(8);
        this.f321307i.setVisibility(8);
        this.f321304f.setTag(this);
        this.f321304f.setOnClickListener(cVar);
        ImageView imageView = (ImageView) view.findViewById(R.id.h_2);
        this.f321295z = imageView;
        imageView.setVisibility(8);
        this.A = vp1.z.f385359f - ((int) TypedValue.applyDimension(1, 20.0f, vp1.z.f385360g));
    }

    @Override // op1.a
    public int h() {
        return 2;
    }

    @Override // op1.l, op1.a
    public void i(qp1.a aVar, int i16, int i17) {
        qp1.j jVar = (qp1.j) aVar;
        String str = jVar.f338715r;
        String str2 = jVar.f338708s;
        if (!w6.k(str)) {
            str = w6.k(str2) ? str2 : null;
        }
        Bitmap bitmapF = x8.K0(str) ? null : t1.f(str, null);
        ImageView imageView = this.f321304f;
        imageView.setImageBitmap(null);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        imageView.setLayoutParams(layoutParams);
        if (bitmapF != null) {
            imageView.setImageBitmap(bitmapF);
        } else {
            imageView.setImageBitmap(null);
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            int i18 = this.A;
            layoutParams2.width = i18;
            layoutParams2.height = i18;
            imageView.setLayoutParams(layoutParams2);
            imageView.setBackgroundColor(Color.parseColor("#f6f6f6"));
            if (x8.K0(jVar.f338710m.f416111u) || x8.K0(jVar.f338710m.f416107s)) {
                m2.e("MicroMsg.EditorImageItemHolder", "data key or url null!!!", null);
            } else {
                com.tencent.mm.plugin.component.editor.f.f91130d.c(new com.tencent.mm.plugin.component.editor.c(jVar.f338710m, false, com.tencent.mm.plugin.component.editor.a.TYPE_FILE, i16));
            }
        }
        boolean z16 = aVar.f338704h;
        ImageView imageView2 = this.f321295z;
        if (z16) {
            imageView2.setVisibility(0);
        } else {
            imageView2.setVisibility(8);
        }
        super.i(aVar, i16, i17);
    }
}
