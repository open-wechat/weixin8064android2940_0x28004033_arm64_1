package am4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.imageview.WeImageButton;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import tl4.n0;

/* loaded from: classes13.dex */
public class h extends c2 {

    /* renamed from: d */
    public final HashMap f4492d = new HashMap();

    /* renamed from: e */
    public final s[] f4493e = {s.Bold, s.Highlight, s.Paragraph_OL, s.Paragraph_UL, s.Paragraph_Todo, s.Paragraph_Separator, s.CurrentTime};

    /* renamed from: f */
    public final WeakReference f4494f;

    /* renamed from: g */
    public final int f4495g;

    /* renamed from: h */
    public final int f4496h;

    /* renamed from: i */
    public final boolean f4497i;

    /* renamed from: m */
    public final boolean f4498m;

    public h(Context context, j jVar) {
        this.f4495g = 0;
        this.f4496h = 0;
        this.f4497i = false;
        this.f4498m = false;
        this.f4494f = new WeakReference(jVar);
        int iH = is4.a.h(context, R.dimen.aip);
        int iH2 = is4.a.h(context, R.dimen.aiq);
        float f16 = context.getResources().getDisplayMetrics().widthPixels;
        Object[] objArr = {Integer.valueOf((int) f16), Integer.valueOf(iH), Integer.valueOf(iH2)};
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Note.WNToolBarAdapter", "parent width: %d, baseBtnWidth: %d, marginToLeft: %d", objArr);
        if (f16 / (r0.length + 1) >= is4.a.h(context, R.dimen.aio)) {
            this.f4497i = true;
            this.f4496h = (int) (f16 / (r0.length + 1));
            return;
        }
        int i17 = iH2 * 2;
        if (((r0.length + 1) * iH) + i17 <= f16) {
            this.f4495g = (int) ((((f16 - (iH * (r0.length + 1))) - i17) / r0.length) / 2.0f);
            return;
        }
        this.f4498m = true;
        int i18 = (int) ((f16 - (iH * 1.5d)) - i17);
        int i19 = i18 / iH;
        int i26 = i18 - (iH * i19);
        if (i26 <= 0 || i19 <= 0) {
            this.f4495g = 0;
        } else {
            this.f4495g = (i26 / i19) / 2;
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f4493e.length;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        i iVar = (i) h3Var;
        s[] sVarArr = this.f4493e;
        if (i16 >= sVarArr.length) {
            return;
        }
        HashMap map = this.f4492d;
        map.put(sVarArr[i16], iVar.f4499d);
        int iOrdinal = sVarArr[i16].ordinal();
        WeImageButton weImageButton = iVar.f4499d;
        switch (iOrdinal) {
            case 0:
                weImageButton.setImageResource(R.raw.icons_outlined_note_b);
                weImageButton.setContentDescription(weImageButton.getContext().getString(R.string.l_t));
                weImageButton.setOnClickListener(new a(this));
                break;
            case 1:
                weImageButton.setImageResource(R.raw.icons_outlined_note_text);
                weImageButton.setContentDescription(weImageButton.getContext().getString(R.string.lyp));
                weImageButton.setOnClickListener(new b(this));
                break;
            case 2:
                weImageButton.setImageResource(R.raw.icons_outlined_note_order);
                weImageButton.setContentDescription(weImageButton.getContext().getString(R.string.l_u));
                weImageButton.setOnClickListener(new c(this));
                break;
            case 3:
                weImageButton.setImageResource(R.raw.icons_outlined_note_item);
                weImageButton.setContentDescription(weImageButton.getContext().getString(R.string.l_x));
                weImageButton.setOnClickListener(new d(this));
                break;
            case 4:
                weImageButton.setImageResource(R.raw.icons_outlined_note_dottedlist);
                weImageButton.setContentDescription(weImageButton.getContext().getString(R.string.l_v));
                weImageButton.setOnClickListener(new e(this));
                break;
            case 5:
                weImageButton.setImageResource(R.raw.icons_outlined_note_todo);
                weImageButton.setContentDescription(weImageButton.getContext().getString(R.string.l_w));
                weImageButton.setOnClickListener(new f(this));
                break;
            case 6:
                weImageButton.setImageResource(R.raw.icons_outlined_note_time);
                weImageButton.setContentDescription(weImageButton.getContext().getString(R.string.lyo));
                weImageButton.setOnClickListener(new g(this));
                break;
        }
        if (this.f4497i) {
            ViewGroup.LayoutParams layoutParams = weImageButton.getLayoutParams();
            if (layoutParams != null) {
                int i17 = this.f4496h;
                layoutParams.width = i17;
                weImageButton.setLayoutParams(layoutParams);
                int iH = (i17 - is4.a.h(weImageButton.getContext(), R.dimen.cz)) / 2;
                int iH2 = is4.a.h(weImageButton.getContext(), R.dimen.cn);
                weImageButton.setPadding(iH, iH2, iH, iH2);
            }
        } else {
            iVar.itemView.getLayoutParams();
            s sVar = sVarArr[i16];
            s sVar2 = s.Bold;
            int i18 = this.f4495g;
            iVar.itemView.setPadding(sVar == sVar2 ? is4.a.h(iVar.itemView.getContext(), R.dimen.aiq) : i18, 0, i18, 0);
        }
        if (map.size() == sVarArr.length) {
            WeakReference weakReference = this.f4494f;
            if (weakReference.get() != null) {
                n0 n0Var = ((NoteEditorUI) ((j) weakReference.get())).f177945n;
                n0Var.n(n0Var.b());
            }
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new i(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.djx, viewGroup, false));
    }
}
