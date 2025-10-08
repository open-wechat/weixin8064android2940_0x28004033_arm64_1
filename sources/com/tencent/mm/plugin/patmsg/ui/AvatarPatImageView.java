package com.tencent.mm.plugin.patmsg.ui;

import a70.e;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import de3.k;
import de3.l;
import ge3.b;
import ge3.j;

/* loaded from: classes7.dex */
public class AvatarPatImageView extends AppCompatImageView implements l {

    /* renamed from: f, reason: collision with root package name */
    public k f144090f;

    /* renamed from: g, reason: collision with root package name */
    public View.OnClickListener f144091g;

    /* renamed from: h, reason: collision with root package name */
    public b f144092h;

    public AvatarPatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    @Override // de3.l
    public k getDoubleClickListener() {
        return this.f144090f;
    }

    @Override // de3.l
    public View.OnClickListener getOnClickListener() {
        return this.f144091g;
    }

    @Override // de3.l
    public int getTagScene() {
        if (getTag(R.id.f42605kq0) == null) {
            return 0;
        }
        return ((Integer) getTag(R.id.f42605kq0)).intValue();
    }

    @Override // de3.l
    public String getTagTalker() {
        return getTag(R.id.f42606kq1) == null ? "" : (String) getTag(R.id.f42606kq1);
    }

    @Override // de3.l
    public String getTagUsername() {
        return (String) getTag(R.id.f42607kq2);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ((j) this.f144092h).a();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f144091g = onClickListener;
        super.setOnClickListener(((j) this.f144092h).f237794d);
    }

    public void setOnDoubleClickListener(k kVar) {
        this.f144090f = kVar;
    }

    public void setTagScene(int i16) {
        setTag(R.id.f42605kq0, Integer.valueOf(i16));
    }

    public void setTagTalker(String str) {
        setTag(R.id.f42606kq1, str);
    }

    public void setTagUsername(String str) {
        String tagUsername = getTagUsername();
        boolean z16 = x8.f182599a;
        if (tagUsername == null) {
            tagUsername = "";
        }
        if (!tagUsername.equals(str)) {
            ((j) this.f144092h).a();
        }
        setTag(R.id.f42607kq2, str);
    }

    public AvatarPatImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        ((e) ((b70.e) n0.c(b70.e.class))).getClass();
        j jVar = new j();
        this.f144092h = jVar;
        jVar.f237791a = this;
    }
}
