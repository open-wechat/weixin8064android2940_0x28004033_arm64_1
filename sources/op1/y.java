package op1;

import android.graphics.Bitmap;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.component.editor.t1;
import com.tencent.mm.plugin.fav.ui.o1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public class y extends l {
    public final ImageView A;
    public com.tencent.mm.plugin.component.editor.e B;
    public r3 C;

    /* renamed from: z */
    public final ImageView f321333z;

    public y(View view, vp1.z zVar) {
        super(view, zVar);
        x xVar = new x(this);
        ImageView imageView = (ImageView) view.findViewById(R.id.nhn);
        this.f321333z = (ImageView) view.findViewById(R.id.p0l);
        imageView.setImageResource(R.raw.shortvideo_play_btn);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.ozf);
        this.A = imageView2;
        this.f321312q.setVisibility(8);
        this.f321307i.setVisibility(8);
        imageView2.setVisibility(8);
        this.f321311p.setTag(this);
        this.f321311p.setOnClickListener(xVar);
    }

    @Override // op1.a
    public int h() {
        return 6;
    }

    @Override // op1.l, op1.a
    public void i(qp1.a aVar, int i16, int i17) {
        qp1.m mVar = (qp1.m) aVar;
        Bitmap bitmapF = t1.f(mVar.f338732s, null);
        if (bitmapF == null && w6.k(mVar.f338715r) && (bitmapF = o1.b(mVar.f338715r)) != null) {
            try {
                if (w6.k(mVar.f338732s)) {
                    w6.h(mVar.f338732s);
                }
                com.tencent.mm.sdk.platformtools.x.z0(bitmapF, 60, Bitmap.CompressFormat.JPEG, mVar.f338732s, false);
            } catch (Exception unused) {
            }
        }
        ImageView imageView = this.f321333z;
        if (bitmapF != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            imageView.setLayoutParams(layoutParams);
            imageView.setImageBitmap(bitmapF);
            imageView.setBackground(null);
        } else {
            DisplayMetrics displayMetrics = imageView.getResources().getDisplayMetrics();
            float f16 = (displayMetrics.density * 40.0f) + 0.5f;
            ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
            int i18 = displayMetrics.widthPixels - ((int) f16);
            layoutParams2.width = i18;
            layoutParams2.height = (i18 * 52) / 68;
            imageView.setLayoutParams(layoutParams2);
            if (x8.K0(mVar.f338710m.f416093m) || x8.K0(mVar.f338710m.f416085h)) {
                m2.e("MicroMsg.EditorVideoItemHolder", "data key or url null!!!", null);
            } else {
                com.tencent.mm.plugin.component.editor.f.f91130d.c(new com.tencent.mm.plugin.component.editor.c(mVar.f338710m, false, com.tencent.mm.plugin.component.editor.a.TYPE_THUMB, i16));
            }
        }
        boolean z16 = aVar.f338704h;
        ImageView imageView2 = this.A;
        if (z16) {
            imageView2.setVisibility(0);
        } else {
            imageView2.setVisibility(8);
        }
        super.i(aVar, i16, i17);
    }
}
