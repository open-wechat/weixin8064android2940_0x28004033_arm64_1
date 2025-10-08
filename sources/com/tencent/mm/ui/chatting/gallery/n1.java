package com.tencent.mm.ui.chatting.gallery;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class n1 extends com.tencent.mm.ui.r9 implements View.OnClickListener {

    /* renamed from: w */
    public static final Map f189161w;

    /* renamed from: x */
    public static final Map f189162x;

    /* renamed from: o */
    public LayoutInflater f189163o;

    /* renamed from: p */
    public boolean f189164p;

    /* renamed from: q */
    public final String f189165q;

    /* renamed from: r */
    public final boolean f189166r;

    /* renamed from: s */
    public final long f189167s;

    /* renamed from: t */
    public final ImageGalleryGridUI f189168t;

    /* renamed from: u */
    public wu0.g f189169u;

    /* renamed from: v */
    public boolean f189170v;

    static {
        HashMap map = new HashMap();
        f189161w = map;
        Integer numValueOf = Integer.valueOf(R.raw.app_attach_file_icon_video_in_gird);
        map.put("avi", numValueOf);
        map.put("m4v", numValueOf);
        map.put("vob", numValueOf);
        map.put("mpeg", numValueOf);
        map.put("mpe", numValueOf);
        map.put("asx", numValueOf);
        map.put("asf", numValueOf);
        map.put("f4v", numValueOf);
        map.put("flv", numValueOf);
        map.put("mkv", numValueOf);
        map.put("wmv", numValueOf);
        map.put("wm", numValueOf);
        map.put("3gp", numValueOf);
        map.put("mp4", numValueOf);
        map.put("rmvb", numValueOf);
        map.put("rm", numValueOf);
        map.put("ra", numValueOf);
        map.put("ram", numValueOf);
        Integer numValueOf2 = Integer.valueOf(R.raw.app_attach_file_icon_music_in_gird);
        map.put("mp3pro", numValueOf2);
        map.put("vqf", numValueOf2);
        map.put("cd", numValueOf2);
        map.put("md", numValueOf2);
        map.put("mod", numValueOf2);
        map.put("vorbis", numValueOf2);
        map.put("au", numValueOf2);
        map.put("amr", numValueOf2);
        map.put("silk", numValueOf2);
        map.put("wma", numValueOf2);
        map.put("mmf", numValueOf2);
        map.put("mid", numValueOf2);
        map.put("midi", numValueOf2);
        map.put("mp3", numValueOf2);
        map.put("aac", numValueOf2);
        map.put("ape", numValueOf2);
        map.put("aiff", numValueOf2);
        map.put("aif", numValueOf2);
        map.put("doc", Integer.valueOf(R.raw.app_attach_file_icon_word_in_gird));
        map.put("docx", Integer.valueOf(R.raw.app_attach_file_icon_word_in_gird));
        map.put("ppt", Integer.valueOf(R.raw.app_attach_file_icon_ppt_in_gird));
        map.put("pptx", Integer.valueOf(R.raw.app_attach_file_icon_ppt_in_gird));
        map.put("xls", Integer.valueOf(R.raw.app_attach_file_icon_excel_in_gird));
        map.put("xlsx", Integer.valueOf(R.raw.app_attach_file_icon_excel_in_gird));
        map.put("pdf", Integer.valueOf(R.raw.app_attach_file_icon_pdf_in_gird));
        map.put(Platform.UNKNOWN, Integer.valueOf(R.raw.app_attach_file_icon_unknow_in_gird));
        HashMap map2 = new HashMap();
        f189162x = map2;
        map2.put("doc", Integer.valueOf(R.color.cj));
        map2.put("docx", Integer.valueOf(R.color.cj));
        map2.put("ppt", Integer.valueOf(R.color.cm));
        map2.put("pptx", Integer.valueOf(R.color.cm));
        map2.put("xls", Integer.valueOf(R.color.cp));
        map2.put("xlsx", Integer.valueOf(R.color.cp));
        map2.put("pdf", Integer.valueOf(R.color.cl));
        map2.put(Platform.UNKNOWN, Integer.valueOf(R.color.cn));
        Integer numValueOf3 = Integer.valueOf(R.color.ck);
        map2.put("mp3pro", numValueOf3);
        map2.put("vqf", numValueOf3);
        map2.put("cd", numValueOf3);
        map2.put("md", numValueOf3);
        map2.put("mod", numValueOf3);
        map2.put("vorbis", numValueOf3);
        map2.put("au", numValueOf3);
        map2.put("amr", numValueOf3);
        map2.put("silk", numValueOf3);
        map2.put("wma", numValueOf3);
        map2.put("mmf", numValueOf3);
        map2.put("mid", numValueOf3);
        map2.put("midi", numValueOf3);
        map2.put("mp3", numValueOf3);
        map2.put("aac", numValueOf3);
        map2.put("ape", numValueOf3);
        map2.put("aiff", numValueOf3);
        map2.put("aif", numValueOf3);
    }

    public n1(Context context, com.tencent.mm.storage.i8 i8Var, long j16, String str) {
        super(context, i8Var);
        this.f189169u = null;
        this.f189170v = false;
        this.f189168t = (ImageGalleryGridUI) context;
        this.f189165q = str;
        ((xt.o) ((yt.u2) bv4.n0.c(yt.u2.class))).getClass();
        boolean zF = bu0.z.f(str);
        this.f189166r = zF;
        if (zF) {
            this.f189167s = j16;
        }
        this.f189164p = nt0.n8.b().F();
        this.f189163o = LayoutInflater.from(context);
        wu0.f fVar = new wu0.f();
        fVar.f417288i = 1;
        fVar.f417301v = true;
        fVar.f417290k = is4.a.B(context) / 3;
        fVar.f417289j = is4.a.B(context) / 3;
        fVar.f417296q = R.color.a0y;
        this.f189169u = fVar.a();
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return false;
    }

    @Override // com.tencent.mm.ui.r9
    public Object d(Object obj, Cursor cursor) {
        com.tencent.mm.storage.i8 i8Var = new com.tencent.mm.storage.i8();
        i8Var.convertFrom(cursor);
        return i8Var;
    }

    @Override // com.tencent.mm.ui.r9, android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        m1 m1Var;
        View viewInflate;
        View view2;
        if (view == null) {
            viewInflate = this.f189163o.inflate(R.layout.bk5, viewGroup, false);
            m1Var = new m1();
            m1Var.f189114a = (ImageView) viewInflate.findViewById(R.id.gtj);
            m1Var.f189116c = viewInflate.findViewById(R.id.p0s);
            TextView textView = (TextView) viewInflate.findViewById(R.id.e2b);
            m1Var.f189117d = textView;
            textView.setVisibility(8);
            m1Var.f189115b = (ImageView) viewInflate.findViewById(R.id.e25);
            m1Var.f189118e = (TextView) viewInflate.findViewById(R.id.p0p);
            View view3 = m1Var.f189116c;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById = viewInflate.findViewById(R.id.mwq);
            m1Var.f189120g = viewFindViewById;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = viewInflate.findViewById(R.id.e2j);
            m1Var.f189121h = viewFindViewById2;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            m1Var.f189119f = (ImageView) viewInflate.findViewById(R.id.gtn);
            m1Var.f189122i = (CheckBox) viewInflate.findViewById(R.id.jdh);
            m1Var.f189123j = viewInflate.findViewById(R.id.jdi);
            viewInflate.setTag(m1Var);
        } else {
            m1Var = (m1) view.getTag();
            viewInflate = view;
        }
        View view4 = m1Var.f189120g;
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList4.add(8);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view5 = m1Var.f189116c;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(8);
        Collections.reverse(arrayList5);
        ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view5, "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view6 = m1Var.f189121h;
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(view6, "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        m1Var.f189117d.setVisibility(8);
        com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) getItem(i16);
        if (i8Var == null) {
            return viewInflate;
        }
        if (this.f189164p) {
            ImageGalleryGridUI imageGalleryGridUI = this.f189168t;
            if (!(imageGalleryGridUI instanceof ImageGalleryGridUI)) {
                throw new IllegalArgumentException("the context should be ImageGalleryGridUI");
            }
            rn0.q qVarU = rn0.q.u(i8Var.X1());
            if (imageGalleryGridUI.f188598h == i16) {
                m1Var.f189119f.setVisibility(0);
                if (!n0.G(i8Var) || qVarU == null || qVarU.f347435i == 3) {
                    if (qVarU != null && qVarU.f347435i == 3) {
                        m1Var.f189115b.setImageDrawable(imageGalleryGridUI.getResources().getDrawable(u(qVarU)));
                    }
                    vu0.a.b().j(v(i8Var), m1Var.f189114a, this.f189169u, new l1(this));
                } else {
                    m1Var.f189115b.setImageDrawable(imageGalleryGridUI.getResources().getDrawable(u(qVarU)));
                    m1Var.f189114a.setImageResource(t(qVarU));
                }
            } else {
                m1Var.f189119f.setVisibility(0);
                m1Var.f189119f.setBackgroundResource(R.color.uj);
                if (!n0.G(i8Var) || qVarU == null || qVarU.f347435i == 3) {
                    if (qVarU != null && qVarU.f347435i == 3) {
                        m1Var.f189115b.setImageDrawable(imageGalleryGridUI.getResources().getDrawable(u(qVarU)));
                    }
                    vu0.a.b().h(v(i8Var), m1Var.f189114a, this.f189169u);
                } else {
                    m1Var.f189115b.setImageDrawable(imageGalleryGridUI.getResources().getDrawable(u(qVarU)));
                    m1Var.f189114a.setImageResource(t(qVarU));
                }
            }
            m1Var.f189114a.setPadding(0, 0, 0, 0);
            int measuredWidth = m1Var.f189114a.getMeasuredWidth();
            int measuredHeight = m1Var.f189114a.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                ViewGroup.LayoutParams layoutParams = m1Var.f189119f.getLayoutParams();
                layoutParams.width = measuredWidth;
                layoutParams.height = measuredHeight;
                m1Var.f189119f.setLayoutParams(layoutParams);
            }
            if (n0.O(i8Var)) {
                View view7 = m1Var.f189116c;
                ArrayList arrayList7 = new ArrayList();
                arrayList7.add(0);
                Collections.reverse(arrayList7);
                ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter", "initVideoTips", "(Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter$ViewHolder;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(view7, "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter", "initVideoTips", "(Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter$ViewHolder;Lcom/tencent/mm/storage/MsgInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                aw0.t2 t2VarS = m0.s(i8Var);
                if (t2VarS != null) {
                    m1Var.f189118e.setText(com.tencent.mm.sdk.platformtools.x8.u(t2VarS.f9976m));
                }
            } else if (n0.N(i8Var)) {
                View view8 = m1Var.f189120g;
                ArrayList arrayList8 = new ArrayList();
                arrayList8.add(0);
                Collections.reverse(arrayList8);
                ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
                ie0.a.f(view8, "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else if (n0.G(i8Var)) {
                View view9 = m1Var.f189121h;
                ArrayList arrayList9 = new ArrayList();
                arrayList9.add(0);
                Collections.reverse(arrayList9);
                view2 = viewInflate;
                ie0.a.d(view9, arrayList9.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter", "initFileName", "(Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter$ViewHolder;Lcom/tencent/mm/message/AppMessage$Content;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
                ie0.a.f(view9, "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter", "initFileName", "(Lcom/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter$ViewHolder;Lcom/tencent/mm/message/AppMessage$Content;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                m1Var.f189117d.setVisibility(0);
                if (qVarU != null) {
                    Object[] objArr = new Object[1];
                    String str = qVarU.f347423f;
                    boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    if (str == null) {
                        str = "";
                    }
                    objArr[0] = str;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryGridAdapter", "initFileName--->content:%s", objArr);
                    if (qVarU.f347435i != 24) {
                        TextView textView2 = m1Var.f189117d;
                        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                        String str2 = qVarU.f347423f;
                        String str3 = str2 != null ? str2 : "";
                        float textSize = m1Var.f189117d.getTextSize();
                        ((w90.e) xVar).getClass();
                        textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(null, str3, textSize));
                    } else {
                        TextView textView3 = m1Var.f189117d;
                        x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                        Context context = m1Var.f189117d.getContext();
                        String string = m1Var.f189117d.getContext().getString(R.string.ce2);
                        float textSize2 = m1Var.f189117d.getTextSize();
                        ((w90.e) xVar2).getClass();
                        textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, string, textSize2));
                    }
                }
            }
            view2 = viewInflate;
        } else {
            view2 = viewInflate;
            m1Var.f189114a.setImageResource(R.drawable.bkr);
        }
        CheckBox checkBox = m1Var.f189122i;
        p3 p3Var = n3.f189191a;
        checkBox.setChecked(p3Var.d(i8Var));
        m1Var.f189122i.setTag(i8Var);
        m1Var.f189123j.setTag(m1Var);
        m1Var.f189123j.setOnClickListener(this);
        if (p3Var.f189243b) {
            m1Var.f189122i.setVisibility(0);
            View view10 = m1Var.f189123j;
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(0);
            Collections.reverse(arrayList10);
            ie0.a.d(view10, arrayList10.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view10.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(view10, "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            m1Var.f189119f.setVisibility(0);
        } else {
            m1Var.f189122i.setVisibility(8);
            View view11 = m1Var.f189123j;
            ArrayList arrayList11 = new ArrayList();
            arrayList11.add(8);
            Collections.reverse(arrayList11);
            ie0.a.d(view11, arrayList11.toArray(), "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view11.setVisibility(((Integer) arrayList11.get(0)).intValue());
            ie0.a.f(view11, "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            m1Var.f189119f.setVisibility(8);
        }
        return view2;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.r9
    public void o() {
        boolean z16 = this.f189166r;
        String str = this.f189165q;
        if (z16) {
            s(nt0.n8.b().k().j(str, this.f189167s));
        } else {
            s(((com.tencent.mm.storage.k8) nt0.n8.b().v()).m1(str));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m1 m1Var = (m1) view.getTag();
        CheckBox checkBox = m1Var.f189122i;
        if (checkBox == null) {
            ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) checkBox.getTag();
        if (i8Var == null) {
            ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        p3 p3Var = n3.f189191a;
        if (p3Var.d(i8Var)) {
            p3Var.e(i8Var);
        } else {
            p3Var.a(i8Var);
        }
        if (p3Var.d(i8Var)) {
            m1Var.f189122i.setChecked(true);
            m1Var.f189119f.setBackgroundResource(R.color.t_);
        } else {
            m1Var.f189122i.setChecked(false);
            m1Var.f189119f.setBackgroundResource(R.color.uj);
        }
        if (!this.f189170v && p3Var.f189242a.size() > 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(219L, 20L, 1L, true);
            this.f189170v = true;
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/gallery/ImageGalleryGridAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.ui.r9
    public void q() {
        boolean z16 = this.f189166r;
        String str = this.f189165q;
        if (z16) {
            s(nt0.n8.b().k().j(str, this.f189167s));
        } else {
            s(((com.tencent.mm.storage.k8) nt0.n8.b().v()).m1(str));
        }
    }

    public final int t(rn0.q qVar) {
        if (qVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryGridAdapter", "getIconId:2131100404", null);
            return R.color.cn;
        }
        int i16 = qVar.f347435i;
        if (i16 == 5 || i16 == 7 || i16 == 15) {
            return R.color.co;
        }
        if (i16 == 6) {
            Map map = f189162x;
            String str = qVar.f347455n;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str == null) {
                str = "";
            }
            if (((HashMap) map).containsKey(str)) {
                StringBuilder sb6 = new StringBuilder("getIconId:");
                String str2 = qVar.f347455n;
                if (str2 == null) {
                    str2 = "";
                }
                sb6.append(((HashMap) map).get(str2));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryGridAdapter", sb6.toString(), null);
                String str3 = qVar.f347455n;
                return ((Integer) ((HashMap) map).get(str3 != null ? str3 : "")).intValue();
            }
        }
        return R.color.cn;
    }

    public final int u(rn0.q qVar) {
        if (qVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryGridAdapter", "getIconId:2131689585", null);
            return R.raw.app_attach_file_icon_unknow_in_gird;
        }
        int i16 = qVar.f347435i;
        if (i16 == 5 || i16 == 7 || i16 == 15) {
            return R.raw.app_attach_file_icon_url_in_gird;
        }
        if (i16 == 3) {
            return R.raw.app_attach_file_icon_music_in_gird;
        }
        if (i16 == 6) {
            Map map = f189161w;
            String str = qVar.f347455n;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str == null) {
                str = "";
            }
            if (((HashMap) map).containsKey(str)) {
                StringBuilder sb6 = new StringBuilder("getIconId:");
                String str2 = qVar.f347455n;
                if (str2 == null) {
                    str2 = "";
                }
                sb6.append(((HashMap) map).get(str2));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryGridAdapter", sb6.toString(), null);
                String str3 = qVar.f347455n;
                return ((Integer) ((HashMap) map).get(str3 != null ? str3 : "")).intValue();
            }
        }
        return R.raw.app_attach_file_icon_unknow_in_gird;
    }

    public final String v(com.tencent.mm.storage.i8 i8Var) {
        String strLb;
        String str;
        com.tencent.mm.pluginsdk.model.app.d dVarO0;
        if (i8Var.isVideo() || i8Var.X2()) {
            strLb = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(i8Var, i8Var.I0(), false);
        } else {
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            strLb = com.tencent.mm.modelimage.c2.ya().p3(i8Var, i8Var.I0(), false);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strLb) && !strLb.endsWith("hd") && com.tencent.mm.vfs.w6.k(strLb.concat("hd"))) {
                strLb = strLb.concat("hd");
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryGridAdapter", "MsgInfoForMonetUri imgPath : %s", strLb);
        if (!i8Var.r2()) {
            return strLb;
        }
        rn0.q qVarU = rn0.q.u(i8Var.j());
        String str2 = (qVarU == null || (str = qVarU.f347459o) == null || str.length() <= 0 || (dVarO0 = com.tencent.mm.pluginsdk.model.app.l5.aa().O0(qVarU.f347459o)) == null) ? null : dVarO0.field_fileFullPath;
        return str2 != null ? str2 : strLb;
    }
}
