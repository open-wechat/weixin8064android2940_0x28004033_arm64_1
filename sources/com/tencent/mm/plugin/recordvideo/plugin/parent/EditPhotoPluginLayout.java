package com.tencent.mm.plugin.recordvideo.plugin.parent;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.appbrand.jsapi.pay.k2;
import com.tencent.mm.plugin.appbrand.jsapi.pay.l;
import com.tencent.mm.plugin.appbrand.jsapi.share.h;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorInputView;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import com.tencent.thumbplayer.core.common.TPCodecParamers;
import fn0.b;
import ki3.i;
import ki3.m;
import ki3.p0;
import ki3.q;
import ki3.q0;
import ki3.s;
import ki3.t;
import ki3.t0;
import ki3.u0;
import ki3.v0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lp1.g;
import m51.u;
import oi3.a;
import org.chromium.base.BaseSwitches;
import qq4.n;
import uh3.y;
import ui3.z;
import ul.f;
import vj.k6;
import yi3.j;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0006\u0010F\u001a\u00020E\u0012\n\b\u0002\u0010H\u001a\u0004\u0018\u00010G\u00a2\u0006\u0004\bI\u0010JJ\b\u0010\u0004\u001a\u00020\u0003H\u0016R$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0004@\u0004X\u0084\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u001a\u001a\u00020\u00158\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010 \u001a\u00020\u001b8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010&\u001a\u00020!8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010,\u001a\u00020'8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u00102\u001a\u00020-8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001a\u00108\u001a\u0002038\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001a\u0010>\u001a\u0002098\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001a\u0010D\u001a\u00020?8\u0004X\u0084\u0004\u00a2\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\u00a8\u0006K"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/plugin/parent/EditPhotoPluginLayout;", "Lcom/tencent/mm/plugin/recordvideo/plugin/parent/BasePluginLayout;", "Lui3/z;", "", "getLayoutId", "Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;", "i", "Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;", "getConfigProvider", "()Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;", "setConfigProvider", "(Lcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;)V", "configProvider", "Lfn0/b;", "m", "Lfn0/b;", "getCaptureInfo", "()Lfn0/b;", "setCaptureInfo", "(Lfn0/b;)V", "captureInfo", "Lki3/v0;", "n", "Lki3/v0;", "getEditPencilPlugin", "()Lki3/v0;", "editPencilPlugin", "Lki3/u0;", "p", "Lki3/u0;", "getEditCropPhotoPlugin", "()Lki3/u0;", "editCropPhotoPlugin", "Lki3/p0;", "q", "Lki3/p0;", "getEditPhotoWrapper", "()Lki3/p0;", "editPhotoWrapper", "Lki3/q;", "r", "Lki3/q;", "getBackToRecordPlugin", "()Lki3/q;", "backToRecordPlugin", "Lki3/t0;", "s", "Lki3/t0;", "getPhotoControlUI", "()Lki3/t0;", "photoControlUI", "Lki3/i;", "t", "Lki3/i;", "getAddEmojiPlugin", "()Lki3/i;", "addEmojiPlugin", "Lki3/s;", "u", "Lki3/s;", "getEditFinishPlugin", "()Lki3/s;", "editFinishPlugin", "Lki3/m;", BaseSwitches.V, "Lki3/m;", "getEditAddTextPlugin", "()Lki3/m;", "editAddTextPlugin", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public class EditPhotoPluginLayout extends BasePluginLayout implements z {

    /* renamed from: h */
    public y f146596h;

    /* renamed from: i, reason: from kotlin metadata */
    public RecordConfigProvider configProvider;

    /* renamed from: m, reason: from kotlin metadata */
    public b captureInfo;

    /* renamed from: n, reason: from kotlin metadata */
    public final v0 editPencilPlugin;

    /* renamed from: o */
    public final a f146600o;

    /* renamed from: p, reason: from kotlin metadata */
    public final u0 editCropPhotoPlugin;

    /* renamed from: q, reason: from kotlin metadata */
    public final p0 editPhotoWrapper;

    /* renamed from: r, reason: from kotlin metadata */
    public final q backToRecordPlugin;

    /* renamed from: s, reason: from kotlin metadata */
    public final t0 photoControlUI;

    /* renamed from: t, reason: from kotlin metadata */
    public final i addEmojiPlugin;

    /* renamed from: u, reason: from kotlin metadata */
    public final s editFinishPlugin;

    /* renamed from: v */
    public final m editAddTextPlugin;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditPhotoPluginLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        View.inflate(context, getLayoutId(), this);
        View viewFindViewById = findViewById(R.id.bet);
        o.f(viewFindViewById, "findViewById(...)");
        t tVar = new t((EditorInputView) viewFindViewById, this);
        View viewFindViewById2 = findViewById(R.id.d7v);
        o.f(viewFindViewById2, "findViewById(...)");
        q qVar = new q((ImageView) viewFindViewById2, this);
        this.backToRecordPlugin = qVar;
        v0 v0Var = new v0(this, this);
        this.editPencilPlugin = v0Var;
        a aVar = new a(this, this);
        this.f146600o = aVar;
        View viewFindViewById3 = findViewById(R.id.d7f);
        o.f(viewFindViewById3, "findViewById(...)");
        i iVar = new i(this, (ImageView) viewFindViewById3, this);
        this.addEmojiPlugin = iVar;
        m mVar = new m(this, this, tVar.f290267f);
        this.editAddTextPlugin = mVar;
        View viewFindViewById4 = findViewById(R.id.d8r);
        o.f(viewFindViewById4, "findViewById(...)");
        u0 u0Var = new u0((ImageView) viewFindViewById4, this);
        this.editCropPhotoPlugin = u0Var;
        View viewFindViewById5 = findViewById(R.id.d8n);
        o.f(viewFindViewById5, "findViewById(...)");
        s sVar = new s(viewFindViewById5, this);
        this.editFinishPlugin = sVar;
        View viewFindViewById6 = findViewById(R.id.kva);
        o.f(viewFindViewById6, "findViewById(...)");
        p0 p0Var = new p0((FrameLayout) viewFindViewById6, this);
        this.editPhotoWrapper = p0Var;
        View viewFindViewById7 = findViewById(R.id.cia);
        o.f(viewFindViewById7, "findViewById(...)");
        t0 t0Var = new t0((ViewGroup) viewFindViewById7, this);
        this.photoControlUI = t0Var;
        View viewFindViewById8 = findViewById(R.id.mqh);
        o.f(viewFindViewById8, "findViewById(...)");
        m2.j("MicroMsg.EditPhotoShadowPlugin", "status bar : " + nk.c(viewFindViewById8.getContext()), null);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, viewFindViewById8.getLayoutParams().height + nk.c(viewFindViewById8.getContext()));
        layoutParams.addRule(12, -1);
        viewFindViewById8.setLayoutParams(layoutParams);
        viewFindViewById8.invalidate();
        iVar.setVisibility(0);
        mVar.setVisibility(0);
        v0Var.f290295g.setVisibility(0);
        getPluginList().add(t0Var);
        getPluginList().add(v0Var);
        getPluginList().add(aVar);
        getPluginList().add(u0Var);
        getPluginList().add(p0Var);
        getPluginList().add(qVar);
        getPluginList().add(iVar);
        getPluginList().add(sVar);
        getPluginList().add(mVar);
    }

    public final i getAddEmojiPlugin() {
        return this.addEmojiPlugin;
    }

    public final q getBackToRecordPlugin() {
        return this.backToRecordPlugin;
    }

    public final b getCaptureInfo() {
        return this.captureInfo;
    }

    public final RecordConfigProvider getConfigProvider() {
        return this.configProvider;
    }

    public final m getEditAddTextPlugin() {
        return this.editAddTextPlugin;
    }

    public final u0 getEditCropPhotoPlugin() {
        return this.editCropPhotoPlugin;
    }

    public final s getEditFinishPlugin() {
        return this.editFinishPlugin;
    }

    public final v0 getEditPencilPlugin() {
        return this.editPencilPlugin;
    }

    public final p0 getEditPhotoWrapper() {
        return this.editPhotoWrapper;
    }

    public int getLayoutId() {
        return R.layout.c9n;
    }

    public final t0 getPhotoControlUI() {
        return this.photoControlUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0061  */
    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(uh3.y r9, com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r10) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recordvideo.plugin.parent.EditPhotoPluginLayout.k(uh3.y, com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider):void");
    }

    public void l(ui3.y status, Bundle bundle) {
        IEmojiInfo iEmojiInfo;
        UICustomParam uICustomParam;
        UICustomParam uICustomParam2;
        o.g(status, "status");
        m2.j("MicroMsg.EditPhotoPluginLayout", "status :" + status + " , param :" + bundle, null);
        int iOrdinal = status.ordinal();
        if (iOrdinal == 32) {
            j.f437087a.j(2, 3L);
            onBackPress();
        }
        k6 k6Var = k6.TEXT;
        p0 p0Var = this.editPhotoWrapper;
        if (iOrdinal == 40) {
            if (bundle != null) {
                CharSequence charSequence = bundle.getCharSequence("PARAM_EDIT_TEXT_CONTENT");
                int i16 = bundle.getInt("PARAM_EDIT_TEXT_COLOR");
                int i17 = bundle.getInt("PARAM_EDIT_TEXT_COLOR_BG_INT");
                String string = bundle.getString("PARAM_EDIT_TEXT_FONT");
                String string2 = charSequence != null ? charSequence.toString() : null;
                o.d(string);
                p0Var.getClass();
                qq4.q qVar = p0Var.f290184o;
                if (qVar != null) {
                    new qq4.a((n) qVar).a(k6Var);
                }
                qq4.q qVar2 = p0Var.f290184o;
                if (qVar2 != null) {
                    ((n) qVar2).r(string2, i16, i17, string);
                    return;
                }
                return;
            }
            return;
        }
        if (iOrdinal == 45) {
            if (bundle != null) {
                this.editAddTextPlugin.z(bundle.getCharSequence("PARAM_EDIT_TEXT_CONTENT"), bundle.getInt("PARAM_EDIT_TEXT_COLOR"), bundle.getInt("PARAM_EDIT_TEXT_COLOR_BG_INT"), "");
                return;
            }
            return;
        }
        if (iOrdinal == 65) {
            p0Var.c(null);
            return;
        }
        a aVar = this.f146600o;
        v0 v0Var = this.editPencilPlugin;
        if (iOrdinal == 91) {
            v0Var.reset();
            qq4.q qVar3 = p0Var.f290184o;
            Bitmap bitmap = qVar3 != null ? ((n) qVar3).f339134f : null;
            if (bitmap != null) {
                aVar.f319977f.setPreImage(bitmap);
            } else {
                aVar.getClass();
            }
            if (bundle != null) {
                int i18 = bundle.getInt("EDIT_FILTER_INDEX_INT");
                float f16 = bundle.getFloat("EDIT_FILTER_COLOR_WEIGHT_FLOAT");
                k6 k6Var2 = k6.FILTER;
                p0Var.f290188s = k6Var2;
                p0Var.f290189t = i18;
                qq4.q qVar4 = p0Var.f290184o;
                if (qVar4 != null) {
                    new qq4.a((n) qVar4).a(k6Var2);
                }
                qq4.q qVar5 = p0Var.f290184o;
                if (qVar5 != null) {
                    new qq4.a((n) qVar5).b(p0Var.f290188s, p0Var.f290189t, Float.valueOf(f16));
                    return;
                }
                return;
            }
            return;
        }
        if (iOrdinal == 109) {
            if (bundle == null || (iEmojiInfo = (IEmojiInfo) bundle.getParcelable("PARAM_EDIT_EMOJI_INFO")) == null) {
                return;
            }
            p0Var.getClass();
            qq4.q qVar6 = p0Var.f290184o;
            if (qVar6 != null) {
                new qq4.a((n) qVar6).a(k6Var);
            }
            qq4.q qVar7 = p0Var.f290184o;
            if (qVar7 != null) {
                ((n) qVar7).q(iEmojiInfo);
                return;
            }
            return;
        }
        t0 t0Var = this.photoControlUI;
        if (iOrdinal == 35 || iOrdinal == 36 || iOrdinal == 51) {
            t0Var.setVisibility(4);
            return;
        }
        boolean z16 = false;
        if (iOrdinal == 52) {
            t0Var.setVisibility(0);
            return;
        }
        k6 k6Var3 = k6.CROP_PHOTO;
        q qVar8 = this.backToRecordPlugin;
        switch (iOrdinal) {
            case 72:
                v0Var.f290294f.setVisibility(4);
                qVar8.setVisibility(4);
                t0Var.getClass();
                t0Var.f290277p = q0.f290198d;
                t0Var.f290270f.setVisibility(4);
                t0Var.f290271g.setVisibility(0);
                if (p0Var.f290188s != k6Var3) {
                    p0Var.f290188s = k6Var3;
                    qq4.q qVar9 = p0Var.f290184o;
                    if (qVar9 != null) {
                        new qq4.a((n) qVar9).a(k6Var3);
                        break;
                    }
                }
                break;
            case h.CTRL_INDEX /* 73 */:
                qVar8.setVisibility(4);
                t0Var.setVisibility(4);
                qq4.q qVar10 = p0Var.f290184o;
                if (qVar10 != null) {
                    new qq4.a((n) qVar10).a(k6.EMOJI);
                    break;
                }
                break;
            case 74:
                qVar8.setVisibility(4);
                t0Var.setVisibility(4);
                qq4.q qVar11 = p0Var.f290184o;
                if (qVar11 != null) {
                    new qq4.a((n) qVar11).a(k6Var);
                    break;
                }
                break;
            default:
                k6 k6Var4 = k6.MOSAIC;
                switch (iOrdinal) {
                    case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
                        if (t0Var.f290268d.getVisibility() != 4) {
                            if (t0Var.f290268d.getVisibility() == 0) {
                                t0Var.setVisibility(4);
                                break;
                            }
                        } else {
                            t0Var.setVisibility(0);
                            break;
                        }
                        break;
                    case TPCodecParamers.TP_PROFILE_H264_MAIN /* 77 */:
                        t0Var.setVisibility(4);
                        break;
                    case u.CTRL_INDEX /* 78 */:
                        t0Var.setVisibility(0);
                        break;
                    case 79:
                        t0Var.a();
                        p0Var.reset();
                        break;
                    case 80:
                        p0Var.f290188s = k6Var4;
                        p0Var.f290189t = 0;
                        qq4.q qVar12 = p0Var.f290184o;
                        if (qVar12 != null) {
                            new qq4.a((n) qVar12).a(k6Var4);
                        }
                        qq4.q qVar13 = p0Var.f290184o;
                        if (qVar13 != null) {
                            new qq4.a((n) qVar13).b(k6Var4, 0, null);
                        }
                        yi3.h hVar = yi3.h.f437076a;
                        yi3.h.c(hVar, "KEY_CLICK_MOSAIC_COUNT_INT", 0, 2, null);
                        hVar.b(8);
                        break;
                    case 81:
                        p0Var.f290188s = k6Var4;
                        p0Var.f290189t = 1;
                        qq4.q qVar14 = p0Var.f290184o;
                        if (qVar14 != null) {
                            new qq4.a((n) qVar14).a(k6Var4);
                        }
                        qq4.q qVar15 = p0Var.f290184o;
                        if (qVar15 != null) {
                            new qq4.a((n) qVar15).b(k6Var4, 1, null);
                        }
                        yi3.h hVar2 = yi3.h.f437076a;
                        yi3.h.c(hVar2, "KEY_CLICK_BRUSH_COUNT_INT", 0, 2, null);
                        hVar2.b(9);
                        break;
                    case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
                        aVar.reset();
                        if (bundle != null) {
                            int i19 = bundle.getInt("EDIT_PHOTO_DOODLE_PENCIL_INDEX_INT");
                            k6 k6Var5 = k6.DOODLE;
                            p0Var.f290188s = k6Var5;
                            p0Var.f290189t = i19;
                            qq4.q qVar16 = p0Var.f290184o;
                            if (qVar16 != null) {
                                new qq4.a((n) qVar16).a(k6Var5);
                            }
                            qq4.q qVar17 = p0Var.f290184o;
                            if (qVar17 != null) {
                                new qq4.a((n) qVar17).b(k6Var5, i19, null);
                                break;
                            }
                        }
                        break;
                    case 83:
                        qq4.q qVar18 = p0Var.f290184o;
                        if (qVar18 != null) {
                            new qq4.a((n) qVar18).b(f.f373953c.a(), -1, null);
                        }
                        qq4.q qVar19 = p0Var.f290184o;
                        if (qVar19 != null) {
                            new qq4.a((n) qVar19).a(p0Var.f290188s);
                        }
                        qq4.q qVar20 = p0Var.f290184o;
                        if (qVar20 != null) {
                            new qq4.a((n) qVar20).b(p0Var.f290188s, p0Var.f290189t, null);
                            break;
                        }
                        break;
                    default:
                        switch (iOrdinal) {
                            case k2.CTRL_INDEX /* 85 */:
                                qVar8.setVisibility(0);
                                t0Var.a();
                                v0Var.a();
                                p0Var.f290188s = k6.DEFAULT;
                                qq4.q qVar21 = p0Var.f290184o;
                                if (qVar21 != null) {
                                    new qq4.a((n) qVar21).b(k6Var3, 1, null);
                                }
                                RecordConfigProvider recordConfigProvider = this.configProvider;
                                if (recordConfigProvider != null && (uICustomParam = recordConfigProvider.f146463o) != null && uICustomParam.f61704w) {
                                    z16 = true;
                                }
                                if (z16) {
                                    z.p(this, ui3.y.C, null, 2, null);
                                    break;
                                }
                                break;
                            case l.CTRL_INDEX /* 86 */:
                                qVar8.setVisibility(0);
                                p0Var.b();
                                v0Var.a();
                                RecordConfigProvider recordConfigProvider2 = this.configProvider;
                                if (recordConfigProvider2 != null && (uICustomParam2 = recordConfigProvider2.f146463o) != null && uICustomParam2.f61704w) {
                                    z16 = true;
                                }
                                if (z16) {
                                    p0Var.c(null);
                                    break;
                                }
                                break;
                            case 87:
                                p0Var.f290188s = k6Var3;
                                qq4.q qVar22 = p0Var.f290184o;
                                if (qVar22 != null) {
                                    new qq4.a((n) qVar22).b(k6Var3, 0, null);
                                    break;
                                }
                                break;
                            case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
                                p0Var.f290188s = k6Var3;
                                qq4.q qVar23 = p0Var.f290184o;
                                if (qVar23 != null) {
                                    new qq4.a((n) qVar23).b(k6Var3, 3, null);
                                    break;
                                }
                                break;
                            case PlayerException.EXCEPTION_IN_CHECK_STATE /* 89 */:
                                qVar8.setVisibility(0);
                                t0Var.setVisibility(0);
                                break;
                        }
                }
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public boolean onBackPress() {
        if (super.onBackPress()) {
            return true;
        }
        g0.INSTANCE.idkeyStat(985L, 124L, 1L, false);
        yi3.h hVar = yi3.h.f437076a;
        hVar.n("KEY_AFTER_EDIT_INT", 0);
        hVar.h();
        y yVar = this.f146596h;
        if (yVar == null) {
            return true;
        }
        y.a(yVar, 0, null, 2, null);
        return true;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public void onDetach() {
        super.onDetach();
        g.f299044a.j("SnsPublishProcess", "mediaEditPageStaytime_", Long.valueOf(getBrowserTimeMs()), jp1.u.f281697e);
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x00d0  */
    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void q(fn0.b r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 545
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recordvideo.plugin.parent.EditPhotoPluginLayout.q(fn0.b):void");
    }

    public final void setCaptureInfo(b bVar) {
        this.captureInfo = bVar;
    }

    public final void setConfigProvider(RecordConfigProvider recordConfigProvider) {
        this.configProvider = recordConfigProvider;
    }
}
