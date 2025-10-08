package i83;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.appbrand.jsapi.picker.l;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import kotlin.jvm.internal.o;
import m83.k;
import qq4.n;
import qq4.q;
import s65.u2;
import ui3.y;
import ui3.z;
import vj.k6;
import vj.q9;

/* loaded from: classes13.dex */
public final class h extends BasePluginLayout implements z {

    /* renamed from: h, reason: collision with root package name */
    public m83.b f268317h;

    /* renamed from: i, reason: collision with root package name */
    public k f268318i;

    /* renamed from: m, reason: collision with root package name */
    public RecordConfigProvider f268319m;

    /* renamed from: n, reason: collision with root package name */
    public final i f268320n;

    /* renamed from: o, reason: collision with root package name */
    public final g f268321o;

    /* renamed from: p, reason: collision with root package name */
    public final View f268322p;

    /* renamed from: q, reason: collision with root package name */
    public Bitmap f268323q;

    /* renamed from: r, reason: collision with root package name */
    public int f268324r;

    /* renamed from: s, reason: collision with root package name */
    public int f268325s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, m83.b statusManager, k kVar) {
        super(context, null);
        o.g(context, "context");
        o.g(statusManager, "statusManager");
        this.f268317h = statusManager;
        this.f268318i = kVar;
        this.f268322p = View.inflate(context, R.layout.ci9, this);
        i iVar = new i(this, this);
        this.f268320n = iVar;
        View viewFindViewById = findViewById(R.id.mb8);
        o.f(viewFindViewById, "findViewById(...)");
        g gVar = new g((FrameLayout) viewFindViewById, this, this.f268318i);
        this.f268321o = gVar;
        getPluginList().add(iVar);
        getPluginList().add(gVar);
    }

    public final Bitmap getBitmap() {
        return this.f268323q;
    }

    public final k getConfig() {
        return this.f268318i;
    }

    public final RecordConfigProvider getConfigProvider() {
        return this.f268319m;
    }

    public final int getMHeight() {
        return this.f268325s;
    }

    public final int getMWidth() {
        return this.f268324r;
    }

    public final g getMultiTalkEditPhotoWrapper() {
        return this.f268321o;
    }

    public final m83.b getStatusManager() {
        return this.f268317h;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0058  */
    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(uh3.y r5, com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r6) {
        /*
            r4 = this;
            java.lang.String r0 = "navigator"
            kotlin.jvm.internal.o.g(r5, r0)
            java.lang.String r0 = "configProvider"
            kotlin.jvm.internal.o.g(r6, r0)
            super.k(r5, r6)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "configProvider "
            r5.<init>(r0)
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r0 = 0
            java.lang.String r1 = "MicroMsg.MultiTalkScreenEditContainerPlugin"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r5, r0)
            r4.f268319m = r6
            kk3.c0 r5 = kk3.c0.f290904a
            r5.b(r6)
            java.util.ArrayList r5 = r4.getPluginList()
            java.util.Iterator r5 = r5.iterator()
        L30:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L64
            java.lang.Object r0 = r5.next()
            ki3.r2 r0 = (ki3.r2) r0
            com.tencent.mm.component.api.jumper.UICustomParam r1 = r6.f146463o
            r2 = 0
            if (r1 == 0) goto L58
            java.util.Map r1 = r1.f61692h
            if (r1 == 0) goto L58
            java.lang.String r3 = r0.name()
            java.util.HashMap r1 = (java.util.HashMap) r1
            java.lang.Object r1 = r1.get(r3)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto L58
            boolean r1 = r1.booleanValue()
            goto L59
        L58:
            r1 = r2
        L59:
            r1 = r1 ^ 1
            if (r1 == 0) goto L5e
            goto L60
        L5e:
            r2 = 8
        L60:
            r0.setVisibility(r2)
            goto L30
        L64:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i83.h.k(uh3.y, com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider):void");
    }

    @Override // ui3.z
    public void l(y status, Bundle bundle) {
        IEmojiInfo iEmojiInfo;
        o.g(status, "status");
        m2.j("MicroMsg.MultiTalkScreenEditContainerPlugin", "status :" + status + " , param :" + bundle, null);
        int iOrdinal = status.ordinal();
        if (iOrdinal == 32) {
            super.onBackPress();
        }
        k6 k6Var = k6.TEXT;
        g gVar = this.f268321o;
        if (iOrdinal == 40) {
            if (bundle != null) {
                CharSequence charSequence = bundle.getCharSequence("PARAM_EDIT_TEXT_CONTENT");
                int i16 = bundle.getInt("PARAM_EDIT_TEXT_COLOR");
                int i17 = bundle.getInt("PARAM_EDIT_TEXT_COLOR_BG_INT");
                String string = charSequence != null ? charSequence.toString() : null;
                q qVar = gVar.f268309n;
                if (qVar != null) {
                    new qq4.a((n) qVar).a(k6Var);
                }
                q qVar2 = gVar.f268309n;
                if (qVar2 != null) {
                    ((n) qVar2).r(string, i16, i17, "");
                    return;
                }
                return;
            }
            return;
        }
        if (iOrdinal != 42) {
            if (iOrdinal == 45) {
                if (bundle != null) {
                    bundle.getCharSequence("PARAM_EDIT_TEXT_CONTENT");
                    bundle.getInt("PARAM_EDIT_TEXT_COLOR");
                    bundle.getInt("PARAM_EDIT_TEXT_COLOR_BG_INT");
                    return;
                }
                return;
            }
            if (iOrdinal == 65) {
                if (gVar.f268311p) {
                    return;
                }
                Context context = gVar.f268310o;
                o.e(context, "null cannot be cast to non-null type android.app.Activity");
                if (((Activity) context).isFinishing()) {
                    return;
                }
                gVar.f268311p = true;
                q9 q9Var = gVar.f268307i;
                if (q9Var != null) {
                    q9Var.g(new a(gVar), true);
                    return;
                }
                return;
            }
            if (iOrdinal == 109) {
                if (bundle == null || (iEmojiInfo = (IEmojiInfo) bundle.getParcelable("PARAM_EDIT_EMOJI_INFO")) == null) {
                    return;
                }
                gVar.getClass();
                q qVar3 = gVar.f268309n;
                if (qVar3 != null) {
                    new qq4.a((n) qVar3).a(k6Var);
                }
                q qVar4 = gVar.f268309n;
                if (qVar4 != null) {
                    ((n) qVar4).q(iEmojiInfo);
                    return;
                }
                return;
            }
            if (iOrdinal == 73) {
                q qVar5 = gVar.f268309n;
                if (qVar5 != null) {
                    new qq4.a((n) qVar5).a(k6.EMOJI);
                    return;
                }
                return;
            }
            if (iOrdinal == 74) {
                q qVar6 = gVar.f268309n;
                if (qVar6 != null) {
                    new qq4.a((n) qVar6).a(k6Var);
                    return;
                }
                return;
            }
            k6 k6Var2 = k6.MOSAIC;
            switch (iOrdinal) {
                case 79:
                    gVar.reset();
                    break;
                case 80:
                    gVar.f268315t = k6Var2;
                    gVar.f268316u = 0;
                    q qVar7 = gVar.f268309n;
                    if (qVar7 != null) {
                        new qq4.a((n) qVar7).a(k6Var2);
                    }
                    q qVar8 = gVar.f268309n;
                    if (qVar8 != null) {
                        new qq4.a((n) qVar8).b(k6Var2, 0, null);
                    }
                    yi3.h hVar = yi3.h.f437076a;
                    yi3.h.c(hVar, "KEY_CLICK_MOSAIC_COUNT_INT", 0, 2, null);
                    hVar.b(8);
                    break;
                case 81:
                    gVar.f268315t = k6Var2;
                    gVar.f268316u = 1;
                    q qVar9 = gVar.f268309n;
                    if (qVar9 != null) {
                        new qq4.a((n) qVar9).a(k6Var2);
                    }
                    q qVar10 = gVar.f268309n;
                    if (qVar10 != null) {
                        new qq4.a((n) qVar10).b(k6Var2, 1, null);
                    }
                    yi3.h hVar2 = yi3.h.f437076a;
                    yi3.h.c(hVar2, "KEY_CLICK_BRUSH_COUNT_INT", 0, 2, null);
                    hVar2.b(9);
                    break;
                case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
                    if (bundle != null) {
                        int i18 = bundle.getInt("EDIT_PHOTO_DOODLE_PENCIL_INDEX_INT");
                        k6 k6Var3 = k6.DOODLE;
                        gVar.f268315t = k6Var3;
                        gVar.f268316u = i18;
                        q qVar11 = gVar.f268309n;
                        if (qVar11 != null) {
                            new qq4.a((n) qVar11).a(k6Var3);
                        }
                        q qVar12 = gVar.f268309n;
                        if (qVar12 != null) {
                            new qq4.a((n) qVar12).b(k6Var3, i18, null);
                            break;
                        }
                    }
                    break;
                case 83:
                    q qVar13 = gVar.f268309n;
                    if (qVar13 != null) {
                        new qq4.a((n) qVar13).b(ul.f.f373953c.a(), -1, null);
                    }
                    q qVar14 = gVar.f268309n;
                    if (qVar14 != null) {
                        new qq4.a((n) qVar14).a(gVar.f268315t);
                    }
                    q qVar15 = gVar.f268309n;
                    if (qVar15 != null) {
                        new qq4.a((n) qVar15).b(gVar.f268315t, gVar.f268316u, null);
                        break;
                    }
                    break;
                case l.CTRL_INDEX /* 84 */:
                    m83.b.c(this.f268317h, m83.a.f303350g, null, 2, null);
                    break;
            }
        }
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout, ki3.r2
    public boolean onBackPress() {
        super.onBackPress();
        return true;
    }

    @Override // com.tencent.mm.plugin.recordvideo.plugin.parent.BasePluginLayout
    public void q(fn0.b bVar) {
        super.q(bVar);
        if (bVar == null || bVar.f231937o == null) {
            return;
        }
        this.f268321o.a(false, bVar);
    }

    public final void setBitmap(Bitmap bitmap) {
        this.f268323q = bitmap;
    }

    public final void setConfig(k kVar) {
        this.f268318i = kVar;
    }

    public final void setConfigProvider(RecordConfigProvider recordConfigProvider) {
        this.f268319m = recordConfigProvider;
    }

    public final void setDrawingEnable(boolean z16) {
        v65.g gVar;
        u2 u2Var = this.f268321o.f268308m;
        if (u2Var == null || (gVar = (v65.g) u2Var.getBaseBoardView()) == null) {
            return;
        }
        gVar.setTouchEnable(z16);
    }

    public final void setMHeight(int i16) {
        this.f268325s = i16;
    }

    public final void setMWidth(int i16) {
        this.f268324r = i16;
    }

    public final void setStatusManager(m83.b bVar) {
        o.g(bVar, "<set-?>");
        this.f268317h = bVar;
    }
}
