package com.tencent.mm.pluginsdk.ui;

import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import qt2.g6;
import vj.j8;

/* loaded from: classes10.dex */
public final class u0 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final q0 f181554e;

    public u0(q0 q0Var) {
        this.f181554e = q0Var;
    }

    @Override // c75.r
    public int e() {
        return R.layout.f44870un;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        int iGa;
        v0 item = (v0) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ImageView imageView = (ImageView) holder.n(R.id.f41865qu3);
        TextView textView = (TextView) holder.n(R.id.hjn);
        TextView textView2 = (TextView) holder.n(R.id.hjf);
        View viewN = holder.n(R.id.qtv);
        View viewN2 = holder.n(R.id.f42720qw4);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/FilePreviewItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/pluginsdk/ui/FileSelectorPreviewUI$PreViewData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/pluginsdk/ui/FilePreviewItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/pluginsdk/ui/FileSelectorPreviewUI$PreViewData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (item.h() == 1) {
            com.tencent.mm.pluginsdk.ui.tools.c2 c2Var = item.f181565d;
            if (c2Var != null) {
                if (imageView != null) {
                    String name = c2Var.f181102h.toString();
                    String str = c2Var.f181107m;
                    kotlin.jvm.internal.o.g(name, "name");
                    String lowerCase = name.toLowerCase();
                    kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
                    if (((pa0.f2) ((j8) bv4.n0.c(j8.class))).da(str)) {
                        iGa = ((pa0.f2) ((j8) bv4.n0.c(j8.class))).ga();
                    } else {
                        boolean z17 = x8.f182599a;
                        String lowerCase2 = lowerCase.toLowerCase();
                        kotlin.jvm.internal.o.f(lowerCase2, "toLowerCase(...)");
                        if (wk5.i0.l(lowerCase2, ".doc", false) || wk5.i0.l(lowerCase2, ".docx", false) || wk5.i0.l(lowerCase2, "wps", false)) {
                            iGa = R.raw.app_attach_file_icon_word;
                        } else {
                            String lowerCase3 = lowerCase.toLowerCase();
                            kotlin.jvm.internal.o.f(lowerCase3, "toLowerCase(...)");
                            if ((Build.VERSION.SDK_INT >= 28 && wk5.i0.l(lowerCase3, ".heic", false)) || wk5.i0.l(lowerCase3, ".bmp", false) || wk5.i0.l(lowerCase3, ".png", false) || wk5.i0.l(lowerCase3, ResourcesUtils.JPG, false) || wk5.i0.l(lowerCase3, ".jpeg", false) || wk5.i0.l(lowerCase3, ".gif", false)) {
                                iGa = R.raw.app_attach_file_icon_photo;
                            } else {
                                String lowerCase4 = lowerCase.toLowerCase();
                                kotlin.jvm.internal.o.f(lowerCase4, "toLowerCase(...)");
                                if (wk5.i0.l(lowerCase4, ".rar", false) || wk5.i0.l(lowerCase4, ".zip", false) || wk5.i0.l(lowerCase4, ".7z", false) || wk5.i0.l(lowerCase4, "tar", false) || wk5.i0.l(lowerCase4, ".iso", false)) {
                                    iGa = R.raw.app_attach_file_icon_rar;
                                } else {
                                    String lowerCase5 = lowerCase.toLowerCase();
                                    kotlin.jvm.internal.o.f(lowerCase5, "toLowerCase(...)");
                                    if (wk5.i0.l(lowerCase5, ".txt", false) || wk5.i0.l(lowerCase5, ".rtf", false)) {
                                        iGa = R.raw.app_attach_file_icon_txt;
                                    } else {
                                        String lowerCase6 = lowerCase.toLowerCase();
                                        kotlin.jvm.internal.o.f(lowerCase6, "toLowerCase(...)");
                                        if (wk5.i0.l(lowerCase6, ".pdf", false)) {
                                            iGa = R.raw.app_attach_file_icon_pdf;
                                        } else {
                                            String lowerCase7 = lowerCase.toLowerCase();
                                            kotlin.jvm.internal.o.f(lowerCase7, "toLowerCase(...)");
                                            if (wk5.i0.l(lowerCase7, ".ppt", false) || wk5.i0.l(lowerCase7, ".pptx", false)) {
                                                iGa = R.raw.app_attach_file_icon_ppt;
                                            } else {
                                                String lowerCase8 = lowerCase.toLowerCase();
                                                kotlin.jvm.internal.o.f(lowerCase8, "toLowerCase(...)");
                                                if (wk5.i0.l(lowerCase8, ".xls", false) || wk5.i0.l(lowerCase8, ".xlsx", false)) {
                                                    iGa = R.raw.app_attach_file_icon_excel;
                                                } else {
                                                    String lowerCase9 = lowerCase.toLowerCase();
                                                    kotlin.jvm.internal.o.f(lowerCase9, "toLowerCase(...)");
                                                    if (wk5.i0.l(lowerCase9, ".mp3", false) || wk5.i0.l(lowerCase9, ".wma", false)) {
                                                        iGa = R.raw.app_attach_file_icon_music;
                                                    } else {
                                                        String lowerCase10 = lowerCase.toLowerCase();
                                                        kotlin.jvm.internal.o.f(lowerCase10, "toLowerCase(...)");
                                                        if (wk5.i0.l(lowerCase10, ".mp4", false) || wk5.i0.l(lowerCase10, ".rm", false)) {
                                                            iGa = R.raw.app_attach_file_icon_video;
                                                        } else {
                                                            String lowerCase11 = lowerCase.toLowerCase();
                                                            kotlin.jvm.internal.o.f(lowerCase11, "toLowerCase(...)");
                                                            if (wk5.i0.l(lowerCase11, ".html", false)) {
                                                                iGa = R.raw.app_attach_file_icon_webpage;
                                                            } else {
                                                                String lowerCase12 = lowerCase.toLowerCase();
                                                                kotlin.jvm.internal.o.f(lowerCase12, "toLowerCase(...)");
                                                                if (wk5.i0.l(lowerCase12, ".key", false)) {
                                                                    iGa = R.raw.app_attach_file_icon_keynote;
                                                                } else {
                                                                    String lowerCase13 = lowerCase.toLowerCase();
                                                                    kotlin.jvm.internal.o.f(lowerCase13, "toLowerCase(...)");
                                                                    if (wk5.i0.l(lowerCase13, ".number", false)) {
                                                                        iGa = R.raw.app_attach_file_icon_number;
                                                                    } else {
                                                                        String lowerCase14 = lowerCase.toLowerCase();
                                                                        kotlin.jvm.internal.o.f(lowerCase14, "toLowerCase(...)");
                                                                        if (wk5.i0.l(lowerCase14, ".ofd", false)) {
                                                                            iGa = R.raw.app_attach_file_icon_ofd;
                                                                        } else {
                                                                            String lowerCase15 = lowerCase.toLowerCase();
                                                                            kotlin.jvm.internal.o.f(lowerCase15, "toLowerCase(...)");
                                                                            iGa = wk5.i0.l(lowerCase15, ".pages", false) ? R.raw.app_attach_file_icon_page : R.raw.app_attach_file_icon_unknow;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    imageView.setImageResource(iGa);
                }
                if (textView != null) {
                    textView.setText(c2Var.f181102h.toString());
                }
                if (textView2 != null) {
                    textView2.setText(x8.e0(c2Var.f181104j));
                }
                if (c2Var.f181108n && !c2Var.f181109o) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilePreviewItemConvert", "begin HighLine animation " + i16, null);
                    c2Var.f181109o = true;
                    viewN.post(new s0(viewN, viewN2, i16));
                }
            }
        } else {
            GalleryItem$MediaItem galleryItem$MediaItem = item.f181566e;
            if (galleryItem$MediaItem != null) {
                g6.c(imageView, galleryItem$MediaItem.getType(), galleryItem$MediaItem.n(), galleryItem$MediaItem.f130043d, galleryItem$MediaItem.f130047h, -1, null, null, galleryItem$MediaItem.f130048i);
                if (textView != null) {
                    z7 z7VarA = z7.a(galleryItem$MediaItem.f130043d);
                    String str2 = z7VarA.f199965f;
                    if (str2 != null) {
                        String strK = e8.k(str2, false, false);
                        if (!str2.equals(strK)) {
                            z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                        }
                    }
                    String strSubstring = z7VarA.f199965f;
                    int iLastIndexOf = strSubstring.lastIndexOf("/");
                    if (iLastIndexOf >= 0) {
                        strSubstring = strSubstring.substring(iLastIndexOf + 1);
                    }
                    textView.setText(strSubstring);
                }
                if (textView2 != null) {
                    textView2.setText(x8.e0(w6.l(galleryItem$MediaItem.f130043d)));
                }
            }
        }
        View viewN3 = holder.n(R.id.qty);
        if (viewN3 != null) {
            viewN3.setOnClickListener(new t0(this, item, i16));
        }
        TextView textView3 = (TextView) holder.n(R.id.qxl);
        if (textView3 != null) {
            oj.p0(textView3.getPaint());
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
