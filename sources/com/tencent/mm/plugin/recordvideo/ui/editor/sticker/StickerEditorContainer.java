package com.tencent.mm.plugin.recordvideo.ui.editor.sticker;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.PhotoEditText;
import com.tencent.mm.view.StickerEditText;
import e80.a1;
import e80.i1;
import gf0.f;
import gk.g0;
import hk3.b;
import hk3.d;
import hk3.i;
import ie0.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import je0.c;
import k70.e;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.o2;
import nt0.p2;
import ph5.n0;
import qq4.n;
import qq4.q;
import s65.f5;
import s65.p5;
import s65.q5;
import ul.g;
import ul.t;
import vj.n9;
import vj.p9;
import vj.q9;
import vj.s;
import wq4.e16;
import wq4.oe0;
import wq4.qe0;
import wq4.re0;
import wq4.se0;
import wq4.ue0;
import wq4.ve0;
import yi.l;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0010B\u001b\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\b\u000b\u0010\fB!\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\b\u000b\u0010\u000fJ\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/sticker/StickerEditorContainer;", "Landroid/widget/FrameLayout;", "Le80/a1;", "Lgk/g0;", "getCurrentArtist", "Lul/t;", "getCurrentItemCache", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "hk3/a", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class StickerEditorContainer extends FrameLayout implements a1 {

    /* renamed from: h */
    public static final /* synthetic */ int f147120h = 0;

    /* renamed from: d */
    public final String f147121d;

    /* renamed from: e */
    public q9 f147122e;

    /* renamed from: f */
    public q5 f147123f;

    /* renamed from: g */
    public i1 f147124g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerEditorContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.f147121d = "MicroMsg.StickerEditor.Container[" + hashCode() + ']';
    }

    public final g0 getCurrentArtist() {
        q presenter;
        q5 q5Var = this.f147123f;
        if (q5Var == null || (presenter = q5Var.getPresenter()) == null) {
            return null;
        }
        q5 q5Var2 = this.f147123f;
        return (g0) ((n) presenter).d(q5Var2 != null ? q5Var2.getTargetFeatureType() : null);
    }

    public final t getCurrentItemCache() {
        g0 currentArtist = getCurrentArtist();
        g gVar = currentArtist != null ? (g) currentArtist.d() : null;
        if (gVar instanceof t) {
            return (t) gVar;
        }
        return null;
    }

    public void d() {
        m2.j(this.f147121d, "exitSticker", null);
        q9 q9Var = this.f147122e;
        if (q9Var != null) {
            q9Var.f();
        }
        q5 q5Var = this.f147123f;
        q presenter = q5Var != null ? q5Var.getPresenter() : null;
        if (presenter != null) {
            ((n) presenter).f339144p = null;
        }
        this.f147124g = null;
    }

    public final qe0 e() {
        int i16;
        LinkedList linkedList;
        g0 currentArtist = getCurrentArtist();
        m2.j(this.f147121d, "genRestoreData: artist:" + currentArtist, null);
        qe0 qe0Var = new qe0();
        g gVar = currentArtist != null ? (g) currentArtist.d() : null;
        t tVar = gVar instanceof t ? (t) gVar : null;
        if (currentArtist == null || currentArtist.d() == null) {
            StringBuilder sb6 = new StringBuilder("generateEditorItemRestoreData: failed, artist:");
            sb6.append(currentArtist);
            sb6.append(", cache:");
            sb6.append(currentArtist != null ? (g) currentArtist.d() : null);
            m2.j("MicroMsg.StickerEditor.InitWorker", sb6.toString(), null);
        } else {
            LinkedList linkedListL = tVar != null ? tVar.l() : null;
            LinkedList linkedList2 = new LinkedList();
            float f16 = 0.5f;
            if (linkedListL == null) {
                StringBuilder sb7 = new StringBuilder("genTextItemRestoreData: failed, artist:");
                sb7.append(currentArtist);
                sb7.append(", itemList size=");
                sb7.append(linkedListL != null ? Integer.valueOf(linkedListL.size()) : null);
                m2.j("MicroMsg.StickerEditor.InitWorker", sb7.toString(), null);
            } else {
                Iterator it = linkedListL.iterator();
                while (it.hasNext()) {
                    gf0.o oVar = (gf0.o) it.next();
                    ve0 ve0Var = new ve0();
                    if (currentArtist.f247723c.width() == 0 || currentArtist.f247723c.height() == 0) {
                        ve0Var.f412432d = f16;
                        ve0Var.f412433e = f16;
                    } else {
                        ve0Var.f412432d = oVar.f237920m.x / currentArtist.f247723c.width();
                        ve0Var.f412433e = oVar.f237920m.y / currentArtist.f247723c.height();
                    }
                    ve0Var.f412434f = oVar.f237963J ? 2 : oVar.I != 0 ? 3 : 1;
                    int i17 = oVar.H;
                    String str = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(i17 & 16777215)}, 1));
                    o.f(str, "format(...)");
                    ve0Var.f412435g = str;
                    String str2 = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(oVar.I & 16777215)}, 1));
                    o.f(str2, "format(...)");
                    ve0Var.f412436h = str2;
                    ve0Var.f412437i = oVar.f237922o;
                    ve0Var.f412438m = oVar.f237921n;
                    ve0Var.f412439n = oVar.L.toString();
                    Bitmap bitmap = oVar.f237917g;
                    ve0Var.f412440o = bitmap != null ? bitmap.getWidth() : 0;
                    Bitmap bitmap2 = oVar.f237917g;
                    ve0Var.f412441p = bitmap2 != null ? bitmap2.getHeight() : 0;
                    linkedList2.add(ve0Var);
                    m2.j("MicroMsg.StickerEditor.InitWorker", "genTextItemRestoreData: mText=" + ((Object) oVar.L) + ", scale=" + oVar.f237922o + ", mColor=" + i17 + ", mBgColor=" + oVar.I, null);
                    f16 = 0.5f;
                }
            }
            if (tVar != null) {
                linkedList = new LinkedList();
                Iterator it5 = tVar.e(true).iterator();
                while (it5.hasNext()) {
                    f fVar = (f) it5.next();
                    if (fVar instanceof gf0.n) {
                        linkedList.add(fVar);
                    }
                }
                i16 = 0;
                tVar.e(false).size();
                tVar.e(true).size();
                linkedList.size();
            } else {
                i16 = 0;
                linkedList = null;
            }
            LinkedList linkedList3 = new LinkedList();
            if (linkedList == null) {
                StringBuilder sb8 = new StringBuilder("genPictureItemRestoreData: failed, artists:");
                sb8.append(currentArtist);
                sb8.append(", itemList size=");
                sb8.append(linkedList != null ? Integer.valueOf(linkedList.size()) : null);
                m2.j("MicroMsg.StickerEditor.InitWorker", sb8.toString(), null);
            } else {
                Iterator it6 = linkedList.iterator();
                while (it6.hasNext()) {
                    gf0.n nVar = (gf0.n) it6.next();
                    se0 se0Var = new se0();
                    if (currentArtist.f247723c.width() == 0 || currentArtist.f247723c.height() == 0) {
                        se0Var.f409825d = 0.5f;
                        se0Var.f409826e = 0.5f;
                    } else {
                        se0Var.f409825d = nVar.f237920m.x / currentArtist.f247723c.width();
                        se0Var.f409826e = nVar.f237920m.y / currentArtist.f247723c.height();
                    }
                    se0Var.f409827f = nVar.f237922o;
                    se0Var.f409828g = nVar.f237921n;
                    se0Var.f409829h = nVar.H;
                    String str3 = nVar.I;
                    if (str3 == null) {
                        str3 = "";
                    }
                    se0Var.f409830i = str3;
                    Bitmap bitmap3 = nVar.f237917g;
                    se0Var.f409831m = bitmap3 != null ? bitmap3.getWidth() : i16;
                    Bitmap bitmap4 = nVar.f237917g;
                    se0Var.f409832n = bitmap4 != null ? bitmap4.getHeight() : i16;
                    linkedList3.add(se0Var);
                }
            }
            qe0Var.f408220d = linkedList2;
            qe0Var.f408221e = linkedList3;
            m2.j("MicroMsg.StickerEditor.InitWorker", "generateEditorItemRestoreData: textItem size=" + qe0Var.f408220d.size() + ", picItem size=" + qe0Var.f408221e.size(), null);
        }
        return qe0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(e80.i1 r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L4
            e80.i1 r6 = r5.f147124g
        L4:
            java.lang.String r0 = r5.f147121d
            r1 = 0
            if (r6 == 0) goto L4e
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "generateSticker start on ["
            r2.<init>(r3)
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.String r3 = r3.getName()
            r2.append(r3)
            r3 = 93
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r2, r1)
            s65.q5 r2 = r5.f147123f
            if (r2 == 0) goto L36
            qq4.q r2 = r2.getPresenter()
            if (r2 == 0) goto L36
            qq4.n r2 = (qq4.n) r2
            r2.c()
        L36:
            r2 = 0
            r5.l(r2)
            vj.q9 r2 = r5.f147122e
            if (r2 == 0) goto L4e
            hk3.a r3 = new hk3.a
            wq4.qe0 r4 = r5.e()
            r3.<init>(r6, r4)
            r6 = 1
            r2.g(r3, r6)
            oh5.f0 r6 = oh5.f0.f319900a
            goto L4f
        L4e:
            r6 = r1
        L4f:
            if (r6 != 0) goto L56
            java.lang.String r6 = "generateSticker: failed callback null"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r6, r1)
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recordvideo.ui.editor.sticker.StickerEditorContainer.f(e80.i1):void");
    }

    public final void g(int i16, qe0 qe0Var) {
        boolean z16;
        g0 currentArtist = getCurrentArtist();
        t currentItemCache = getCurrentItemCache();
        String str = this.f147121d;
        if (currentArtist == null || currentItemCache == null) {
            m2.j(str, "restore: artists or artistCache null", null);
            return;
        }
        i iVar = i.f262447a;
        if (qe0Var == null) {
            z16 = false;
        } else {
            g gVar = (g) currentArtist.d();
            if (gVar.e(false) == null) {
                ((g) currentArtist.d()).F(false);
            }
            o.f(gVar.e(false), "getStack(...)");
            if (!r7.isEmpty()) {
                m2.j("MicroMsg.StickerEditor.InitWorker", "restore skip", null);
                z16 = false;
            } else {
                LinkedList textItemRestoreDataList = qe0Var.f408220d;
                o.f(textItemRestoreDataList, "textItemRestoreDataList");
                LinkedList picItemRestoreDataList = qe0Var.f408221e;
                o.f(picItemRestoreDataList, "picItemRestoreDataList");
                m2.j("MicroMsg.StickerEditor.InitWorker", "restoreEditorItemWithSnapShot: textItemList size=" + textItemRestoreDataList.size() + ", picItemList size=" + picItemRestoreDataList.size(), null);
                if (i16 == 1) {
                    iVar.a(picItemRestoreDataList, i16, currentArtist);
                    iVar.b(textItemRestoreDataList, i16, currentArtist);
                } else if (i16 == 2) {
                    iVar.b(textItemRestoreDataList, i16, currentArtist);
                    iVar.a(picItemRestoreDataList, i16, currentArtist);
                }
                z16 = true;
            }
        }
        m2.j(str, "restore result=" + z16 + ", save alive " + currentItemCache.T(true) + " last " + currentItemCache.T(false), null);
        currentArtist.q();
    }

    public qe0 h(int i16, qe0 restoreData, Bitmap bitmap) {
        gf0.o oVarK;
        gf0.o oVarK2;
        o.g(restoreData, "restoreData");
        String str = this.f147121d;
        if (bitmap != null) {
            LinkedList textItemRestoreDataList = restoreData.f408220d;
            o.f(textItemRestoreDataList, "textItemRestoreDataList");
            ve0 ve0Var = (ve0) n0.X(textItemRestoreDataList);
            String str2 = ve0Var != null ? ve0Var.f412439n : null;
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Boolean.TRUE);
            arrayList.add(config);
            Collections.reverse(arrayList);
            String str3 = str2;
            a.d(bitmap, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/sticker/StickerEditorContainer", "replaceTextBitmap", "(ILcom/tencent/mm/protocal/protobuf/EditorItemRestoreData;Landroid/graphics/Bitmap;)Lcom/tencent/mm/protocal/protobuf/EditorItemRestoreData;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
            Bitmap bitmapCopy = bitmap.copy((Bitmap.Config) arrayList.get(0), ((Boolean) arrayList.get(1)).booleanValue());
            a.e(bitmap, bitmapCopy, "com/tencent/mm/plugin/recordvideo/ui/editor/sticker/StickerEditorContainer", "replaceTextBitmap", "(ILcom/tencent/mm/protocal/protobuf/EditorItemRestoreData;Landroid/graphics/Bitmap;)Lcom/tencent/mm/protocal/protobuf/EditorItemRestoreData;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
            t currentItemCache = getCurrentItemCache();
            gf0.o oVarK3 = currentItemCache != null ? currentItemCache.k(true) : null;
            StringBuilder sb6 = new StringBuilder("replaceTextBitmap stickerTextItem size:");
            t currentItemCache2 = getCurrentItemCache();
            sb6.append(currentItemCache2 != null ? Integer.valueOf(currentItemCache2.l().size()) : null);
            sb6.append(" aliveStickerItem:");
            sb6.append(oVarK3);
            sb6.append(", targetType:");
            sb6.append(i16);
            sb6.append(", text:");
            sb6.append(str3);
            sb6.append("\uff0ctextBitmap:");
            sb6.append(bitmap);
            sb6.append("(memory:");
            sb6.append(bitmap.getByteCount());
            sb6.append(",size:");
            sb6.append(bitmap.getWidth());
            sb6.append('*');
            sb6.append(bitmap.getHeight());
            sb6.append("),copyBitmap:");
            sb6.append(bitmapCopy);
            sb6.append("(memory:");
            sb6.append(bitmapCopy.getByteCount());
            sb6.append(",size:");
            sb6.append(bitmapCopy.getWidth());
            sb6.append('*');
            sb6.append(bitmapCopy.getHeight());
            sb6.append(')');
            m2.j(str, sb6.toString(), null);
            if (oVarK3 != null) {
                oVarK3.K(bitmapCopy, str3);
            } else {
                g(i16, restoreData);
                t currentItemCache3 = getCurrentItemCache();
                if (currentItemCache3 != null && (oVarK2 = currentItemCache3.k(false)) != null) {
                    oVarK2.K(bitmapCopy, str3);
                }
                t currentItemCache4 = getCurrentItemCache();
                if (currentItemCache4 != null) {
                    currentItemCache4.I(false);
                }
            }
        } else {
            t currentItemCache5 = getCurrentItemCache();
            gf0.o oVarK4 = currentItemCache5 != null ? currentItemCache5.k(true) : null;
            StringBuilder sb7 = new StringBuilder("replaceTextBitmap stickerTextItem size:");
            t currentItemCache6 = getCurrentItemCache();
            sb7.append(currentItemCache6 != null ? Integer.valueOf(currentItemCache6.l().size()) : null);
            sb7.append(",clear!");
            m2.j(str, sb7.toString(), null);
            if (oVarK4 != null) {
                oVarK4.clear();
            } else {
                g(i16, restoreData);
                t currentItemCache7 = getCurrentItemCache();
                if (currentItemCache7 != null && (oVarK = currentItemCache7.k(false)) != null) {
                    oVarK.clear();
                }
                t currentItemCache8 = getCurrentItemCache();
                if (currentItemCache8 != null) {
                    currentItemCache8.I(false);
                }
            }
        }
        return e();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0007  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public wq4.qe0 i(int r4, float r5, float r6) {
        /*
            r3 = this;
            r0 = 1
            r1 = 0
            if (r4 == r0) goto L14
            r2 = 2
            if (r4 == r2) goto L9
        L7:
            r4 = r1
            goto L1e
        L9:
            ul.t r4 = r3.getCurrentItemCache()
            if (r4 == 0) goto L7
            gf0.n r4 = r4.j(r0)
            goto L1e
        L14:
            ul.t r4 = r3.getCurrentItemCache()
            if (r4 == 0) goto L7
            gf0.o r4 = r4.k(r0)
        L1e:
            if (r4 == 0) goto L28
            r4.x(r5, r6)
            wq4.qe0 r4 = r3.e()
            return r4
        L28:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recordvideo.ui.editor.sticker.StickerEditorContainer.i(int, float, float):wq4.qe0");
    }

    public void j(boolean z16, float f16) {
        gf0.o oVarK;
        m2.j(this.f147121d, "showTextInput customInputViewTextSize:" + f16, null);
        q5 q5Var = this.f147123f;
        if (q5Var != null) {
            if (f16 > 0.0f) {
                q5Var.f352603y = f16;
                PhotoEditText photoEditText = q5Var.f352472t;
                StickerEditText stickerEditText = photoEditText instanceof StickerEditText ? (StickerEditText) photoEditText : null;
                if (stickerEditText != null) {
                    stickerEditText.setTextSize(f16);
                }
            }
            t currentItemCache = getCurrentItemCache();
            if (currentItemCache == null || (oVarK = currentItemCache.k(true)) == null) {
                return;
            }
            Objects.toString(oVarK.L);
            float f17 = oVarK.f237920m.x;
            g0 currentArtist = getCurrentArtist();
            if (currentArtist != null) {
                currentArtist.I(oVarK);
            }
        }
    }

    public final void k(e16 configData, i1 callback) {
        q presenter;
        o.g(configData, "configData");
        o.g(callback, "callback");
        String str = this.f147121d;
        m2.j(str, "startInit: ", null);
        ue0 ue0Var = configData.f397843g;
        Rect rect = new Rect(ue0Var.f411559d, ue0Var.f411560e, ue0Var.f411561f, ue0Var.f411562g);
        re0 re0Var = configData.f397842f;
        Rect rect2 = new Rect(re0Var.f408984d, re0Var.f408985e, re0Var.f408986f, re0Var.f408987g);
        m2.j(str, "initEditor safeRect=" + rect + ", outputRect=" + rect2, null);
        ((e) ((l70.e) bv4.n0.c(l70.e.class))).getClass();
        l lVar = new l();
        this.f147122e = lVar;
        n9 n9Var = new n9();
        n9Var.f383233b = false;
        n9Var.f383234c = false;
        n9Var.f383238g = false;
        n9Var.f383232a = p9.LIVE_STICKER;
        n9Var.f383237f = rect2;
        n9Var.f383235d = str;
        lVar.d(n9Var);
        q9 q9Var = this.f147122e;
        s sVarC = q9Var != null ? q9Var.c(getContext()) : null;
        o.e(sVarC, "null cannot be cast to non-null type com.tencent.mm.view.StickerDrawingView");
        q5 q5Var = (q5) sVarC;
        this.f147123f = q5Var;
        re0 re0Var2 = configData.f397842f;
        Rect rect3 = new Rect(re0Var2.f408984d, re0Var2.f408985e, re0Var2.f408986f, re0Var2.f408987g);
        float f16 = configData.f397841e;
        v65.i iVar = (v65.i) q5Var.getBaseBoardView();
        if (iVar != null) {
            iVar.setFinalGenerateBitmapOutputRect(rect3);
        }
        ((n) q5Var.getPresenter()).w(rect3.right - rect3.left, rect3.bottom - rect3.top);
        ((n) q5Var.getPresenter()).f339146r = new w55.f(f16, f16, null, 4, null);
        m2.j(str, "initDrawingView: outputBitmapRect=" + rect3, null);
        int i16 = configData.f397847n;
        q5Var.setBottomControlBarMode(i16 != 1 ? i16 != 2 ? f5.f352438d : f5.f352440f : f5.f352439e);
        oe0 oe0Var = configData.f397845i;
        int i17 = oe0Var.f406504d;
        int i18 = oe0Var.f406505e;
        int i19 = oe0Var.f406506f;
        int i26 = oe0Var.f406507g;
        o2 o2Var = new o2(i17, i18, i19, i26);
        View view = q5Var.f352466n;
        if (view != null && q5Var.I != null) {
            q5Var.G = o2Var;
            View viewFindViewById = view.findViewById(R.id.d8f);
            View viewFindViewById2 = q5Var.f352466n.findViewById(R.id.auj);
            ViewGroup.LayoutParams layoutParams = viewFindViewById != null ? viewFindViewById.getLayoutParams() : null;
            RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.topMargin += i18;
                viewFindViewById.setLayoutParams(layoutParams2);
            }
            ViewGroup.LayoutParams layoutParams3 = viewFindViewById2 != null ? viewFindViewById2.getLayoutParams() : null;
            RelativeLayout.LayoutParams layoutParams4 = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 != null) {
                layoutParams4.bottomMargin += i26;
                viewFindViewById2.setLayoutParams(layoutParams4);
            }
            View view2 = q5Var.I;
            ViewGroup.LayoutParams layoutParams5 = view2 != null ? view2.getLayoutParams() : null;
            FrameLayout.LayoutParams layoutParams6 = layoutParams5 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams5 : null;
            if (layoutParams6 != null) {
                layoutParams6.bottomMargin = is4.a.h(q5Var.getContext(), R.dimen.cn) + i26;
                View view3 = q5Var.I;
                if (view3 != null) {
                    view3.setLayoutParams(layoutParams6);
                }
            }
        }
        q5Var.h(configData.f397845i.f406508h);
        float f17 = configData.f397845i.f406509i;
        if (f17 > 0.0f) {
            q5Var.f352603y = f17;
            PhotoEditText photoEditText = q5Var.f352472t;
            StickerEditText stickerEditText = photoEditText instanceof StickerEditText ? (StickerEditText) photoEditText : null;
            if (stickerEditText != null) {
                stickerEditText.setTextSize(f17);
            }
        }
        oe0 oe0Var2 = configData.f397845i;
        int i27 = oe0Var2.f406510m;
        int i28 = oe0Var2.f406511n;
        PhotoEditText photoEditText2 = q5Var.f352472t;
        StickerEditText stickerEditText2 = photoEditText2 instanceof StickerEditText ? (StickerEditText) photoEditText2 : null;
        if (stickerEditText2 != null) {
            stickerEditText2.d(i27);
            if (i28 > 0 && !o.b("\u3000", "")) {
                Paint paint = new Paint();
                paint.setTextSize(stickerEditText2.getTextSize());
                stickerEditText2.setMaxWidth((int) ((paint.measureText("\u3000") * i28) + stickerEditText2.getPaddingLeft() + stickerEditText2.getPaddingRight()));
            }
        }
        addView(q5Var);
        ue0 safeRect = configData.f397843g;
        o.f(safeRect, "safeRect");
        g0 currentArtist = getCurrentArtist();
        if (currentArtist != null) {
            int i29 = safeRect.f411559d;
            int i36 = safeRect.f411560e;
            int i37 = safeRect.f411561f;
            int i38 = safeRect.f411562g;
            Matrix matrixH = currentArtist.h();
            Matrix matrix = new Matrix();
            matrixH.invert(matrix);
            RectF rectF = new RectF(i29, i36, i37, i38);
            matrix.mapRect(rectF);
            currentArtist.f247724d = new Rect(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        }
        int i39 = configData.f397840d;
        qe0 editorItemRestoreData = configData.f397844h;
        o.f(editorItemRestoreData, "editorItemRestoreData");
        g(i39, editorItemRestoreData);
        this.f147124g = callback;
        q5 q5Var2 = this.f147123f;
        if (q5Var2 != null) {
            q5Var2.setCancelDrawCallback(new hk3.c(this, callback, configData));
        }
        q5 q5Var3 = this.f147123f;
        if (q5Var3 != null) {
            q5Var3.setConfirmDrawCallback(new d(this, callback));
        }
        q5 q5Var4 = this.f147123f;
        if (q5Var4 != null && (presenter = q5Var4.getPresenter()) != null) {
            ((n) presenter).f339144p = new hk3.e(this, callback);
        }
        int i46 = configData.f397840d;
        if (i46 != 1) {
            if (i46 != 2) {
                return;
            }
            m2.j(str, "handlePictureItem: ", null);
            l(true);
            post(new b(this));
            return;
        }
        l(true);
        t currentItemCache = getCurrentItemCache();
        gf0.o oVarK = currentItemCache != null ? currentItemCache.k(false) : null;
        StringBuilder sb6 = new StringBuilder("handleTextItem: lastTextItem exist=");
        sb6.append(oVarK != null);
        m2.j(str, sb6.toString(), null);
        q5 q5Var5 = this.f147123f;
        if (q5Var5 != null) {
            n nVar = (n) q5Var5.getPresenter();
            nVar.getClass();
            new qq4.a(nVar).a(q5Var5.getTargetFeatureType());
            if (oVarK == null) {
                ((n) q5Var5.getPresenter()).t();
                q5Var5.getTextEditView().requestFocus();
                q5Var5.getTextEditView().postDelayed(new p5(q5Var5), q5Var5.C);
            } else {
                q5.e(q5Var5, p2.f314397g, false, 2, null);
                oVarK.y(true);
                q5 q5Var6 = this.f147123f;
                if (q5Var6 != null) {
                    q5Var6.j();
                }
            }
        }
    }

    public final void l(boolean z16) {
        int visibility = getVisibility();
        int i16 = z16 ? 0 : 8;
        setVisibility(i16);
        m2.j(this.f147121d, "updateSelfVisibility: from " + visibility + " to " + i16, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m2.j(this.f147121d, "onAttachedToWindow: ", null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m2.j(this.f147121d, "onDetachedFromWindow: ", null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerEditorContainer(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.f147121d = "MicroMsg.StickerEditor.Container[" + hashCode() + ']';
    }
}
