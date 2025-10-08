package com.tencent.mm.plugin.music.ui;

import android.content.Context;
import android.graphics.drawable.PaintDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import da3.o2;
import da3.p1;
import da3.r1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes9.dex */
public class w extends tw4.h implements p1 {

    /* renamed from: g */
    public final int f142031g;

    /* renamed from: h */
    public final int f142032h;

    /* renamed from: i */
    public int f142033i;

    /* renamed from: m */
    public final HashMap f142034m;

    /* renamed from: n */
    public final r1 f142035n;

    /* renamed from: o */
    public int f142036o;

    /* renamed from: p */
    public final int f142037p;

    /* renamed from: q */
    public final boolean f142038q;

    /* renamed from: r */
    public final q3 f142039r;

    public w(Context context, int i16, boolean z16) {
        super(context);
        this.f142031g = is4.a.b(a3.f181960a, 26);
        this.f142032h = is4.a.b(a3.f181960a, 260);
        this.f142039r = new q3(Looper.getMainLooper());
        this.f142034m = new HashMap();
        r1 r1Var = new r1();
        this.f142035n = r1Var;
        r1Var.f209513b = this;
        this.f142037p = i16;
        this.f142038q = z16;
    }

    @Override // tw4.h
    public int a() {
        return ((ArrayList) ((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).f21339e).size();
    }

    @Override // tw4.h
    public View b(View view, ViewGroup viewGroup, int i16) {
        v vVar;
        if (view == null) {
            view = LayoutInflater.from(this.f367644d).inflate(R.layout.c4e, viewGroup, false);
            vVar = new v(this);
            vVar.f141974b = (MusicItemLayout) view.findViewById(R.id.jz7);
            vVar.f141979g = (TextView) view.findViewById(R.id.jzj);
            vVar.f141981i = (LyricView) view.findViewById(R.id.j7q);
            vVar.f141975c = view.findViewById(R.id.of);
            vVar.f141976d = view.findViewById(R.id.og);
            vVar.f141977e = view.findViewById(R.id.oh);
            vVar.f141978f = (CdnImageView) view.findViewById(R.id.oe);
            vVar.f141980h = (TextView) view.findViewById(R.id.jzz);
            view.setTag(vVar);
        } else {
            vVar = (v) view.getTag();
        }
        ArrayList arrayList = (ArrayList) ((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).f21339e;
        int size = (i16 - 100000) % arrayList.size();
        if (size < 0) {
            size += arrayList.size();
        }
        ia3.a aVarX0 = o2.da().x0((String) arrayList.get(size));
        this.f142034m.put(Integer.valueOf(i16), view);
        vVar.c(aVarX0, false);
        return view;
    }

    @Override // tw4.h
    public void c(View view, int i16) {
        this.f142034m.remove(Integer.valueOf(i16));
    }

    public void d(ia3.a aVar, int[] iArr) {
        Iterator it = this.f142034m.entrySet().iterator();
        while (it.hasNext()) {
            v vVar = (v) ((View) ((Map.Entry) it.next()).getValue()).getTag();
            if (vVar.f141973a.field_musicId.equals(aVar.field_musicId)) {
                m2.j("MicroMsg.Music.MusicMainAdapter", "onColorReady: %s", vVar.f141973a.field_songName);
                int i16 = iArr[0];
                int i17 = iArr[1];
                vVar.f141974b.setBackgroundColor(i16);
                vVar.f141981i.setLyricColor(i17);
                vVar.f141978f.setBackgroundColor(i16);
                r rVar = new r(vVar, i16);
                PaintDrawable paintDrawable = new PaintDrawable();
                paintDrawable.setShape(new RectShape());
                paintDrawable.setShaderFactory(rVar);
                vVar.f141976d.setBackgroundDrawable(paintDrawable);
                s sVar = new s(vVar, (i16 & 16777215) | 1426063360);
                PaintDrawable paintDrawable2 = new PaintDrawable();
                paintDrawable2.setShape(new RectShape());
                paintDrawable2.setShaderFactory(sVar);
                vVar.f141977e.setBackgroundDrawable(paintDrawable2);
                vVar.f141979g.setTextColor(i17);
                vVar.f141980h.setTextColor(i17);
                ((MusicMainUI) this.f367644d).M6(aVar);
            }
        }
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f142033i;
    }
}
