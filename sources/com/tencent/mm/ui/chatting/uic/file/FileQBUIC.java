package com.tencent.mm.ui.chatting.uic.file;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.QBReaderLoadEndEvent;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.pluginsdk.ui.tools.n3;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import ft4.f;
import hl.v;
import jy4.e;
import kotlin.jvm.internal.o;
import lw.g0;
import nz4.s1;
import nz4.t1;
import nz4.x1;
import ob3.a;
import oh5.g;
import oh5.h;
import oh5.n;
import rn0.q;

/* loaded from: classes6.dex */
public final class FileQBUIC extends a implements n3 {

    /* renamed from: d, reason: collision with root package name */
    public final g f190238d;

    /* renamed from: e, reason: collision with root package name */
    public final IListener f190239e;

    /* renamed from: f, reason: collision with root package name */
    public di5.a f190240f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileQBUIC(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f190238d = h.a(new x1(this));
        final b0 b0Var = b0.f50648d;
        this.f190239e = new IListener<QBReaderLoadEndEvent>(b0Var) { // from class: com.tencent.mm.ui.chatting.uic.file.FileQBUIC$mLoadEndListener$1
            {
                this.__eventId = -1362078743;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                BaseMvvmActivity baseMvvmActivityC3;
                QBReaderLoadEndEvent event = (QBReaderLoadEndEvent) iEvent;
                o.g(event, "event");
                FileQBUIC fileQBUIC = this.f190241d;
                e eVarI3 = fileQBUIC.I3();
                if ((eVarI3 != null ? eVarI3.f284732J : false) && (baseMvvmActivityC3 = fileQBUIC.C3()) != null) {
                    baseMvvmActivityC3.finish();
                }
                return false;
            }
        };
    }

    public final e I3() {
        f fVarD3 = D3();
        if (fVarD3 != null) {
            return (e) fVarD3.getState();
        }
        return null;
    }

    public final v J3() {
        return (v) ((n) this.f190238d).getValue();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.n3
    public g0 b5() {
        String strG;
        String str;
        g73.f fVar;
        if (this.f190240f == null) {
            e eVarI3 = I3();
            String string = (eVarI3 == null || (fVar = eVarI3.f284737i) == null) ? null : fVar.getString(fVar.f236587d + 13);
            q qVarU = q.u(string);
            String str2 = "";
            if (qVarU == null) {
                m2.e("MicroMsg.AppAttachDownLoadUtil", "parse content error?? content:%s", string);
                strG = "";
            } else {
                bs.v vVar = (bs.v) n0.c(bs.v.class);
                String str3 = qVarU.f347455n;
                ((as.a) vVar).getClass();
                strG = com.tencent.mm.pluginsdk.ui.tools.f.g(str3);
                o.f(strG, "getMimeTypeByExt(...)");
            }
            e eVarI32 = I3();
            if (eVarI32 != null && (str = eVarI32.R) != null) {
                str2 = str;
            }
            this.f190240f = new s1(this, ((as.a) ((bs.v) n0.c(bs.v.class))).aa(strG, 0), str2);
        }
        di5.a aVar = this.f190240f;
        if (aVar != null) {
            return (g0) aVar.invoke();
        }
        throw new IllegalStateException("pageTypeCreator must be initialized before calling createPageType()");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new t1(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        this.f190239e.alive();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f190239e.dead();
    }
}
