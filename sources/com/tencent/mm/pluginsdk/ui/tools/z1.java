package com.tencent.mm.pluginsdk.ui.tools;

import android.content.ContentResolver;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.provider.MediaStore;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.LoadingTipsView;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class z1 extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final String f181536d = "MicroMsg.FileSelectorAdapter";

    /* renamed from: e, reason: collision with root package name */
    public final int f181537e = 4;

    /* renamed from: f, reason: collision with root package name */
    public List f181538f;

    /* renamed from: g, reason: collision with root package name */
    public final List f181539g;

    /* renamed from: h, reason: collision with root package name */
    public final n1 f181540h;

    /* renamed from: i, reason: collision with root package name */
    public final r1 f181541i;

    /* renamed from: m, reason: collision with root package name */
    public final l2 f181542m;

    /* renamed from: n, reason: collision with root package name */
    public int f181543n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ FileSelectorUI f181544o;

    public z1(FileSelectorUI fileSelectorUI) {
        this.f181544o = fileSelectorUI;
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        kotlin.jvm.internal.o.f(listSynchronizedList, "synchronizedList(...)");
        this.f181538f = listSynchronizedList;
        List listSynchronizedList2 = Collections.synchronizedList(new ArrayList());
        kotlin.jvm.internal.o.f(listSynchronizedList2, "synchronizedList(...)");
        this.f181539g = listSynchronizedList2;
        this.f181540h = new n1(fileSelectorUI, this);
        this.f181541i = new r1(fileSelectorUI, this);
        this.f181542m = new l2(fileSelectorUI, this);
        this.f181543n = 1;
    }

    public final boolean a(c2 c2Var) {
        Iterator it = this.f181539g.iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            c2 c2Var2 = (c2) it.next();
            if (c2Var2.f181141a == 4) {
                if (c2Var.f181141a == 4 && (c2Var instanceof d2) && ((d2) c2Var).f181126q) {
                    boolean z16 = c2Var.f181100f == c2Var2.f181100f;
                    boolean z17 = c2Var.f181104j == c2Var2.f181104j;
                    boolean zB = kotlin.jvm.internal.o.b(c2Var.f181103i, c2Var2.f181103i);
                    if (z17 && z16 && zB) {
                        return true;
                    }
                }
            } else if (String.valueOf(c2Var.f181103i).equals(c2Var2.f181103i) && c2Var2.f181100f == c2Var.f181100f && c2Var2.f181098d == c2Var.f181098d && kotlin.jvm.internal.o.b(c2Var2.f181099e, c2Var.f181099e)) {
                return true;
            }
        }
    }

    public final int c(String str, String str2) {
        String lowerCase = str.toLowerCase();
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        if (((pa0.f2) ((vj.j8) bv4.n0.c(vj.j8.class))).da(str2)) {
            return ((pa0.f2) ((vj.j8) bv4.n0.c(vj.j8.class))).ga();
        }
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        String lowerCase2 = lowerCase.toLowerCase();
        kotlin.jvm.internal.o.f(lowerCase2, "toLowerCase(...)");
        boolean z17 = true;
        if (wk5.i0.l(lowerCase2, ".doc", false) || wk5.i0.l(lowerCase2, ".docx", false) || wk5.i0.l(lowerCase2, "wps", false)) {
            return R.raw.app_attach_file_icon_word;
        }
        if (h(lowerCase)) {
            return R.raw.app_attach_file_icon_photo;
        }
        String lowerCase3 = lowerCase.toLowerCase();
        kotlin.jvm.internal.o.f(lowerCase3, "toLowerCase(...)");
        if (wk5.i0.l(lowerCase3, ".rar", false) || wk5.i0.l(lowerCase3, ".zip", false) || wk5.i0.l(lowerCase3, ".7z", false) || wk5.i0.l(lowerCase3, "tar", false) || wk5.i0.l(lowerCase3, ".iso", false)) {
            return R.raw.app_attach_file_icon_rar;
        }
        String lowerCase4 = lowerCase.toLowerCase();
        kotlin.jvm.internal.o.f(lowerCase4, "toLowerCase(...)");
        if (wk5.i0.l(lowerCase4, ".txt", false) || wk5.i0.l(lowerCase4, ".rtf", false)) {
            return R.raw.app_attach_file_icon_txt;
        }
        String lowerCase5 = lowerCase.toLowerCase();
        kotlin.jvm.internal.o.f(lowerCase5, "toLowerCase(...)");
        if (wk5.i0.l(lowerCase5, ".pdf", false)) {
            return R.raw.app_attach_file_icon_pdf;
        }
        String lowerCase6 = lowerCase.toLowerCase();
        kotlin.jvm.internal.o.f(lowerCase6, "toLowerCase(...)");
        if (wk5.i0.l(lowerCase6, ".ppt", false) || wk5.i0.l(lowerCase6, ".pptx", false)) {
            return R.raw.app_attach_file_icon_ppt;
        }
        String lowerCase7 = lowerCase.toLowerCase();
        kotlin.jvm.internal.o.f(lowerCase7, "toLowerCase(...)");
        if (wk5.i0.l(lowerCase7, ".xls", false) || wk5.i0.l(lowerCase7, ".xlsx", false)) {
            return R.raw.app_attach_file_icon_excel;
        }
        String lowerCase8 = lowerCase.toLowerCase();
        kotlin.jvm.internal.o.f(lowerCase8, "toLowerCase(...)");
        if (wk5.i0.l(lowerCase8, ".mp3", false) || wk5.i0.l(lowerCase8, ".wma", false)) {
            return R.raw.app_attach_file_icon_music;
        }
        String lowerCase9 = lowerCase.toLowerCase();
        kotlin.jvm.internal.o.f(lowerCase9, "toLowerCase(...)");
        if (!wk5.i0.l(lowerCase9, ".mp4", false) && !wk5.i0.l(lowerCase9, ".rm", false)) {
            z17 = false;
        }
        if (z17) {
            return R.raw.app_attach_file_icon_video;
        }
        String lowerCase10 = lowerCase.toLowerCase();
        kotlin.jvm.internal.o.f(lowerCase10, "toLowerCase(...)");
        if (wk5.i0.l(lowerCase10, ".html", false)) {
            return R.raw.app_attach_file_icon_webpage;
        }
        String lowerCase11 = lowerCase.toLowerCase();
        kotlin.jvm.internal.o.f(lowerCase11, "toLowerCase(...)");
        if (wk5.i0.l(lowerCase11, ".key", false)) {
            return R.raw.app_attach_file_icon_keynote;
        }
        String lowerCase12 = lowerCase.toLowerCase();
        kotlin.jvm.internal.o.f(lowerCase12, "toLowerCase(...)");
        if (wk5.i0.l(lowerCase12, ".number", false)) {
            return R.raw.app_attach_file_icon_number;
        }
        String lowerCase13 = lowerCase.toLowerCase();
        kotlin.jvm.internal.o.f(lowerCase13, "toLowerCase(...)");
        if (wk5.i0.l(lowerCase13, ".ofd", false)) {
            return R.raw.app_attach_file_icon_ofd;
        }
        String lowerCase14 = lowerCase.toLowerCase();
        kotlin.jvm.internal.o.f(lowerCase14, "toLowerCase(...)");
        return wk5.i0.l(lowerCase14, ".pages", false) ? R.raw.app_attach_file_icon_page : R.raw.app_attach_file_icon_unknow;
    }

    @Override // android.widget.Adapter
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public e2 getItem(int i16) {
        return (e2) this.f181538f.get(i16);
    }

    public final ArrayList f(List list) {
        int i16;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        String str = "";
        while (it.hasNext()) {
            c2 c2Var = (c2) it.next();
            if (c2Var == null || 1 == (i16 = c2Var.f181141a)) {
                com.tencent.mm.sdk.platformtools.m2.e(this.f181536d, c2Var == null ? "getListItemFromData, fileItem=null" : "getListItemFromData, type:FileType.TYPE_INVALID", null);
            } else {
                if (4 != i16 && !kotlin.jvm.internal.o.b(str, c2Var.f181143c)) {
                    f2 f2Var = new f2(this.f181544o);
                    String str2 = c2Var.f181143c;
                    f2Var.f181143c = str2;
                    if (str2 == null) {
                        str2 = "";
                    }
                    f2Var.f181141a = 2;
                    arrayList.add(f2Var);
                    str = str2;
                }
                arrayList.add(c2Var);
            }
        }
        return arrayList;
    }

    public final Bitmap g(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f181536d, "getThumbnail fail, path not exist", null);
            return null;
        }
        FileSelectorUI fileSelectorUI = this.f181544o;
        Cursor cursorQuery = fileSelectorUI.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, new String[]{"_id"}, "_data=?", new String[]{str}, null);
        if (cursorQuery != null) {
            if (cursorQuery.moveToFirst()) {
                int i16 = cursorQuery.getInt(cursorQuery.getColumnIndex("_id"));
                cursorQuery.close();
                ContentResolver contentResolver = fileSelectorUI.getContentResolver();
                je0.a aVar = new je0.a();
                aVar.c(null);
                ThreadLocal threadLocal = je0.c.f279565a;
                aVar.c(3);
                aVar.c(Long.valueOf(i16));
                aVar.c(contentResolver);
                Object obj = new Object();
                ie0.a.d(obj, aVar.b(), "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI$FileSelectorAdapter", "getThumbnail", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "android/provider/MediaStore$Images$Thumbnails_EXEC_", "getThumbnail", "(Landroid/content/ContentResolver;JILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
                ContentResolver contentResolver2 = (ContentResolver) aVar.a(0);
                je0.c.f279565a.set(aVar);
                long jLongValue = ((Long) aVar.a(1)).longValue();
                je0.a aVarA = je0.c.a();
                Bitmap thumbnail = MediaStore.Images.Thumbnails.getThumbnail(contentResolver2, jLongValue, ((Integer) aVarA.a(2)).intValue(), (BitmapFactory.Options) aVarA.a(3));
                ie0.a.e(obj, thumbnail, "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI$FileSelectorAdapter", "getThumbnail", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "android/provider/MediaStore$Images$Thumbnails_EXEC_", "getThumbnail", "(Landroid/content/ContentResolver;JILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
                return thumbnail;
            }
            cursorQuery.close();
        }
        return null;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f181538f.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        return getItem(i16).f181141a;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup parent) {
        v1 v1Var;
        View viewInflate;
        t1 t1Var;
        View viewInflate2;
        TextView textView;
        View view2;
        u1 u1Var;
        View view3;
        kotlin.jvm.internal.o.g(parent, "parent");
        e2 item = getItem(i16);
        int i17 = item.f181141a;
        if (i17 == 2) {
            if (view == null) {
                viewInflate = View.inflate(parent.getContext(), R.layout.f44872ad3, null);
                v1Var = new v1(this);
                View viewFindViewById = viewInflate.findViewById(R.id.hjn);
                kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
                v1Var.f181469a = (TextView) viewFindViewById;
                viewInflate.setTag(v1Var);
            } else {
                Object tag = view.getTag();
                kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.pluginsdk.ui.tools.FileSelectorUI.FileSelectorAdapter.TimeViewHolder");
                v1Var = (v1) tag;
                viewInflate = view;
            }
            TextView textView2 = v1Var.f181469a;
            if (textView2 != null) {
                textView2.setText(item.f181143c);
            }
            return viewInflate;
        }
        FileSelectorUI fileSelectorUI = this.f181544o;
        if (i17 != 3) {
            String str = this.f181536d;
            if (i17 != 4) {
                com.tencent.mm.sdk.platformtools.m2.f(str, "impossible path, Kick felixzhou!", null);
                kotlin.jvm.internal.o.d(view);
                return view;
            }
            if (view == null) {
                View viewInflate3 = View.inflate(parent.getContext(), R.layout.bau, null);
                u1 u1Var2 = new u1(this);
                FrameLayout frameLayout = (FrameLayout) viewInflate3.findViewById(R.id.hje);
                u1Var2.f181450a = frameLayout;
                View viewFindViewById2 = frameLayout != null ? frameLayout.findViewById(R.id.hjd) : null;
                kotlin.jvm.internal.o.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.CheckBox");
                u1Var2.f181451b = (CheckBox) viewFindViewById2;
                u1Var2.f181452c = (ImageView) viewInflate3.findViewById(R.id.hhr);
                u1Var2.f181453d = (TextView) viewInflate3.findViewById(R.id.hjn);
                u1Var2.f181454e = (TextView) viewInflate3.findViewById(R.id.hjf);
                u1Var2.f181455f = (TextView) viewInflate3.findViewById(R.id.hjl);
                FrameLayout frameLayout2 = u1Var2.f181450a;
                if (frameLayout2 != null) {
                    frameLayout2.setOnClickListener(new y1(this));
                }
                viewInflate3.setTag(u1Var2);
                view3 = viewInflate3;
                u1Var = u1Var2;
            } else {
                Object tag2 = view.getTag();
                kotlin.jvm.internal.o.e(tag2, "null cannot be cast to non-null type com.tencent.mm.pluginsdk.ui.tools.FileSelectorUI.FileSelectorAdapter.FolderViewHolder");
                u1Var = (u1) tag2;
                view3 = view;
            }
            try {
                d2 d2Var = (d2) item;
                TextView textView3 = u1Var.f181453d;
                if (textView3 != null) {
                    textView3.setText(d2Var.f181102h);
                }
                if (d2Var.f181126q) {
                    int i18 = fileSelectorUI.f180930e;
                    if (3 == i18 || 4 == i18) {
                        FrameLayout frameLayout3 = u1Var.f181450a;
                        if (frameLayout3 != null) {
                            frameLayout3.setVisibility(8);
                        }
                    } else {
                        FrameLayout frameLayout4 = u1Var.f181450a;
                        if (frameLayout4 != null) {
                            frameLayout4.setVisibility(0);
                        }
                    }
                    TextView textView4 = u1Var.f181454e;
                    if (textView4 != null) {
                        textView4.setVisibility(0);
                    }
                    TextView textView5 = u1Var.f181455f;
                    if (textView5 != null) {
                        textView5.setVisibility(0);
                    }
                    TextView textView6 = u1Var.f181454e;
                    if (textView6 != null) {
                        textView6.setText(com.tencent.mm.sdk.platformtools.x8.e0(d2Var.f181104j));
                    }
                    TextView textView7 = u1Var.f181455f;
                    if (textView7 != null) {
                        textView7.setText(qp4.m1.f(fileSelectorUI.getContext(), d2Var.f181100f, true));
                    }
                    CharSequence charSequence = d2Var.f181102h;
                    if (h(charSequence.toString())) {
                        z1 z1Var = fileSelectorUI.f180935m;
                        if (z1Var == null) {
                            kotlin.jvm.internal.o.o("adapter");
                            throw null;
                        }
                        Bitmap bitmapG = z1Var.g(d2Var.f181103i);
                        if (bitmapG != null) {
                            ImageView imageView = u1Var.f181452c;
                            if (imageView != null) {
                                imageView.setImageBitmap(bitmapG);
                            }
                        } else {
                            ImageView imageView2 = u1Var.f181452c;
                            if (imageView2 != null) {
                                imageView2.setImageResource(c(charSequence.toString(), d2Var.f181107m));
                            }
                        }
                    } else {
                        ImageView imageView3 = u1Var.f181452c;
                        if (imageView3 != null) {
                            imageView3.setImageResource(c(charSequence.toString(), d2Var.f181107m));
                        }
                    }
                } else {
                    ImageView imageView4 = u1Var.f181452c;
                    if (imageView4 != null) {
                        imageView4.setImageResource(R.raw.app_attach_file_icon_folders);
                    }
                    FrameLayout frameLayout5 = u1Var.f181450a;
                    if (frameLayout5 != null) {
                        frameLayout5.setVisibility(8);
                    }
                    TextView textView8 = u1Var.f181454e;
                    if (textView8 != null) {
                        textView8.setVisibility(0);
                    }
                    TextView textView9 = u1Var.f181455f;
                    if (textView9 != null) {
                        textView9.setVisibility(8);
                    }
                    TextView textView10 = u1Var.f181454e;
                    if (textView10 != null) {
                        textView10.setText(fileSelectorUI.getString(R.string.ceo, Integer.valueOf(d2Var.f181125p)));
                    }
                }
                CheckBox checkBox = u1Var.f181451b;
                if (checkBox != null) {
                    checkBox.setChecked(a((c2) item));
                }
                FrameLayout frameLayout6 = u1Var.f181450a;
                if (frameLayout6 != null) {
                    frameLayout6.setTag(Integer.valueOf(i16));
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e(str, e16.getMessage(), "item is ListFileItem:" + (item instanceof c2));
            }
            return view3;
        }
        if (view == null) {
            viewInflate2 = View.inflate(parent.getContext(), R.layout.f44869ad2, null);
            t1Var = new t1(this);
            View viewFindViewById3 = viewInflate2.findViewById(R.id.hje);
            kotlin.jvm.internal.o.e(viewFindViewById3, "null cannot be cast to non-null type android.widget.FrameLayout");
            FrameLayout frameLayout7 = (FrameLayout) viewFindViewById3;
            t1Var.f181430a = frameLayout7;
            View viewFindViewById4 = frameLayout7.findViewById(R.id.hjd);
            kotlin.jvm.internal.o.e(viewFindViewById4, "null cannot be cast to non-null type android.widget.CheckBox");
            t1Var.f181431b = (CheckBox) viewFindViewById4;
            View viewFindViewById5 = viewInflate2.findViewById(R.id.hhr);
            kotlin.jvm.internal.o.e(viewFindViewById5, "null cannot be cast to non-null type android.widget.ImageView");
            t1Var.f181432c = (ImageView) viewFindViewById5;
            View viewFindViewById6 = viewInflate2.findViewById(R.id.hjn);
            kotlin.jvm.internal.o.e(viewFindViewById6, "null cannot be cast to non-null type android.widget.TextView");
            t1Var.f181433d = (TextView) viewFindViewById6;
            View viewFindViewById7 = viewInflate2.findViewById(R.id.hjf);
            kotlin.jvm.internal.o.e(viewFindViewById7, "null cannot be cast to non-null type android.widget.TextView");
            t1Var.f181434e = (TextView) viewFindViewById7;
            View viewFindViewById8 = viewInflate2.findViewById(R.id.hjl);
            kotlin.jvm.internal.o.e(viewFindViewById8, "null cannot be cast to non-null type android.widget.TextView");
            t1Var.f181435f = (TextView) viewFindViewById8;
            View viewFindViewById9 = viewInflate2.findViewById(R.id.hhn);
            kotlin.jvm.internal.o.e(viewFindViewById9, "null cannot be cast to non-null type android.widget.TextView");
            t1Var.f181436g = (TextView) viewFindViewById9;
            t1Var.f181437h = viewInflate2.findViewById(R.id.hi_);
            t1Var.f181438i = viewInflate2.findViewById(R.id.jrb);
            if (getCount() - 1 == i16 && (view2 = t1Var.f181437h) != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(4);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI$FileSelectorAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI$FileSelectorAdapter", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            FrameLayout frameLayout8 = t1Var.f181430a;
            if (frameLayout8 != null) {
                frameLayout8.setOnClickListener(new w1(this));
            }
            View view4 = t1Var.f181438i;
            if (view4 != null) {
                view4.setOnClickListener(new x1(this));
            }
            viewInflate2.setTag(t1Var);
        } else {
            Object tag3 = view.getTag();
            kotlin.jvm.internal.o.e(tag3, "null cannot be cast to non-null type com.tencent.mm.pluginsdk.ui.tools.FileSelectorUI.FileSelectorAdapter.FileViewHolder");
            t1Var = (t1) tag3;
            viewInflate2 = view;
        }
        TextView textView11 = t1Var.f181433d;
        if (textView11 != null) {
            textView11.setText(((c2) item).f181102h);
        }
        int i19 = fileSelectorUI.f180930e;
        if (3 == i19 || 4 == i19) {
            FrameLayout frameLayout9 = t1Var.f181430a;
            if (frameLayout9 != null) {
                frameLayout9.setVisibility(8);
            }
        } else {
            FrameLayout frameLayout10 = t1Var.f181430a;
            if (frameLayout10 != null) {
                frameLayout10.setVisibility(0);
            }
        }
        TextView textView12 = t1Var.f181434e;
        if (textView12 != null) {
            textView12.setVisibility(0);
        }
        TextView textView13 = t1Var.f181435f;
        if (textView13 != null) {
            textView13.setVisibility(0);
        }
        TextView textView14 = t1Var.f181433d;
        if (textView14 != null) {
            textView14.setText(((c2) item).f181102h);
        }
        TextView textView15 = t1Var.f181434e;
        if (textView15 != null) {
            textView15.setText(com.tencent.mm.sdk.platformtools.x8.e0(((c2) item).f181104j));
        }
        c2 c2Var = (c2) item;
        if (c2Var.f181105k == 2 && (textView = t1Var.f181434e) != null) {
            textView.setText(">" + ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Db() + "MB");
        }
        TextView textView16 = t1Var.f181435f;
        if (textView16 != null) {
            textView16.setText(qp4.m1.f(fileSelectorUI.getContext(), c2Var.f181100f, true));
        }
        ImageView imageView5 = t1Var.f181432c;
        if (imageView5 != null) {
            imageView5.setImageResource(c(c2Var.f181102h.toString(), c2Var.f181107m));
        }
        TextView textView17 = t1Var.f181436g;
        if (textView17 != null) {
            textView17.setText(c2Var.f181101g);
        }
        CheckBox checkBox2 = t1Var.f181431b;
        if (checkBox2 != null) {
            checkBox2.setChecked(a(c2Var));
        }
        FrameLayout frameLayout11 = t1Var.f181430a;
        if (frameLayout11 != null) {
            frameLayout11.setTag(Integer.valueOf(i16));
        }
        View view5 = t1Var.f181438i;
        if (view5 != null) {
            view5.setTag(Integer.valueOf(i16));
        }
        View view6 = t1Var.f181438i;
        if (view6 != null) {
            view6.setContentDescription(fileSelectorUI.getContext().getString(R.string.f47171oo));
        }
        return viewInflate2;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return this.f181537e;
    }

    public final boolean h(String fileName) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        String lowerCase = fileName.toLowerCase();
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        return (Build.VERSION.SDK_INT >= 28 && wk5.i0.l(lowerCase, ".heic", false)) || wk5.i0.l(lowerCase, ".bmp", false) || wk5.i0.l(lowerCase, ".png", false) || wk5.i0.l(lowerCase, ResourcesUtils.JPG, false) || wk5.i0.l(lowerCase, ".jpeg", false) || wk5.i0.l(lowerCase, ".gif", false);
    }

    public final void j() {
        int i16 = this.f181543n;
        this.f181538f = i16 != 1 ? i16 != 2 ? i16 != 3 ? new ArrayList() : f(this.f181542m.f181414f) : f(this.f181541i.f181414f) : f(this.f181540h.f181414f);
        FileSelectorUI fileSelectorUI = this.f181544o;
        int i17 = fileSelectorUI.f180945w;
        if (i17 == 1 || i17 == 2) {
            ListView listView = fileSelectorUI.f180932g;
            if (listView == null) {
                kotlin.jvm.internal.o.o("listView");
                throw null;
            }
            listView.setVisibility(0);
            notifyDataSetChanged();
        } else {
            ListView listView2 = fileSelectorUI.f180932g;
            if (listView2 == null) {
                kotlin.jvm.internal.o.o("listView");
                throw null;
            }
            listView2.setVisibility(8);
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f181536d, "loadData: size:" + this.f181538f + " selectedTabType:" + fileSelectorUI.f180945w + " fromType:" + this.f181543n, null);
    }

    public final void k() {
        int i16;
        j();
        int size = this.f181538f.size();
        FileSelectorUI fileSelectorUI = this.f181544o;
        if (size > 0 || !(1 == (i16 = this.f181543n) || 2 == i16)) {
            LoadingTipsView loadingTipsView = fileSelectorUI.f180934i;
            if (loadingTipsView == null) {
                return;
            }
            loadingTipsView.setVisibility(8);
            return;
        }
        LoadingTipsView loadingTipsView2 = fileSelectorUI.f180934i;
        if (loadingTipsView2 != null) {
            loadingTipsView2.a();
        }
    }

    public final void l(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        Object tag = v16.getTag();
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        int iIntValue = num != null ? num.intValue() : -1;
        if (iIntValue != -1) {
            m(v16, iIntValue);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e(this.f181536d, "onSelectorWrapperClicked: v:" + v16, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m(android.view.View r24, int r25) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.ui.tools.z1.m(android.view.View, int):void");
    }

    public final void n(String content) {
        kotlin.jvm.internal.o.g(content, "content");
        int i16 = this.f181543n;
        this.f181538f = i16 != 1 ? i16 != 2 ? i16 != 3 ? new ArrayList() : f(this.f181542m.c(content)) : f(this.f181541i.c(content)) : f(this.f181540h.c(content));
        notifyDataSetChanged();
    }

    public final void o(int i16) {
        if (!(i16 != 1 ? i16 != 2 ? i16 != 3 ? true : this.f181542m.f181416h : this.f181541i.f181416h : this.f181540h.f181416h)) {
            if (i16 == 1) {
                n1 n1Var = this.f181540h;
                FileSelectorUI fileSelectorUI = n1Var.f181335r;
                LoadingTipsView loadingTipsView = fileSelectorUI.f180934i;
                if (loadingTipsView != null) {
                    loadingTipsView.setVisibility(0);
                }
                LoadingTipsView loadingTipsView2 = fileSelectorUI.f180934i;
                if (loadingTipsView2 != null) {
                    loadingTipsView2.c();
                }
                n1Var.f181416h = false;
                n1Var.f181417i = 0;
                n1Var.f181413e = 30;
                ((rd5.t0) rd5.t0.f344539d).g(new l1(n1Var));
            } else if (i16 == 2) {
                r1 r1Var = this.f181541i;
                FileSelectorUI fileSelectorUI2 = r1Var.f181405o;
                LoadingTipsView loadingTipsView3 = fileSelectorUI2.f180934i;
                if (loadingTipsView3 != null) {
                    loadingTipsView3.setVisibility(0);
                }
                LoadingTipsView loadingTipsView4 = fileSelectorUI2.f180934i;
                if (loadingTipsView4 != null) {
                    loadingTipsView4.c();
                }
                r1Var.f181416h = false;
                r1Var.f181417i = 0;
                r1Var.f181413e = 100;
                ((rd5.t0) rd5.t0.f344539d).g(new q1(r1Var));
            } else if (i16 == 3) {
                l2 l2Var = this.f181542m;
                l2Var.getClass();
                l2Var.f181312o = new com.tencent.mm.vfs.r6(vj0.b.Z());
                l2Var.f181315r = false;
                l2Var.e(new com.tencent.mm.vfs.r6(vj0.b.Z()));
            }
        }
        this.f181543n = i16;
        j();
    }

    public final void p(String path) throws UnsupportedEncodingException {
        kotlin.jvm.internal.o.g(path, "path");
        if (this.f181543n != 3) {
            return;
        }
        this.f181542m.e(new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(path)));
        z1 z1Var = this.f181544o.f180935m;
        if (z1Var != null) {
            z1Var.j();
        } else {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
    }
}
