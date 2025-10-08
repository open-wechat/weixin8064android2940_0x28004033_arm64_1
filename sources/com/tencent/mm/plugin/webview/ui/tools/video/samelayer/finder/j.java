package com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder;

import ah0.v;
import android.text.TextUtils;
import bv4.n0;
import cl2.z;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.platformtools.m2;
import dl2.w;
import dz0.w6;
import gb0.z0;
import hb0.m0;
import java.util.LinkedList;
import kotlin.Metadata;
import oe2.p4;
import pp2.f5;
import sf2.d3;
import wq4.q04;
import wq4.st2;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/video/samelayer/finder/j;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Lcom/tencent/mm/plugin/webview/ui/tools/video/samelayer/finder/WebViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes2.dex */
final class j implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        FinderObjectDesc objectDesc;
        LinkedList<FinderMedia> media;
        FinderMedia finderMedia;
        IPCString iPCString = (IPCString) obj;
        if (iPCString != null) {
            String str = iPCString.f64406d;
            if (!(str == null || str.length() == 0)) {
                f5 f5Var = (f5) n0.c(f5.class);
                String str2 = iPCString.f64406d;
                if (str2 == null) {
                    str2 = "";
                }
                long jY = v.Y(str2);
                w6 w6Var = (w6) f5Var;
                w6Var.getClass();
                m2.j("Finder.FinderCommonFeatureService", "tryGetFinderVideoInfoForMp objectId:" + jY, null);
                FinderObject finderObjectOg = w6Var.og(jY, "", 184, "");
                st2 st2Var = new st2();
                st2Var.set(0, finderObjectOg);
                if (finderObjectOg != null && (objectDesc = finderObjectOg.getObjectDesc()) != null && (media = objectDesc.getMedia()) != null && (finderMedia = (FinderMedia) ph5.n0.X(media)) != null) {
                    q04 q04VarI = z.i(finderMedia);
                    p4 p4VarC = ej2.h.f221756a.c(finderObjectOg.getId(), q04VarI, false);
                    st2Var.set(1, p4VarC.m());
                    st2Var.set(2, p4VarC.getUrl());
                    st2Var.set(3, p4VarC.getPath());
                    st2Var.set(4, Integer.valueOf(((z0) ((m0) n0.c(m0.class))).da(1, p4VarC.getPath())));
                    st2Var.set(5, p4VarC.g());
                    st2Var.set(6, p4VarC.i());
                    st2Var.set(7, p4VarC.h());
                    st2Var.set(8, Boolean.valueOf(q04VarI.getInteger(39) == 1));
                    st2Var.set(9, 184);
                    st2Var.set(13, Integer.valueOf(p4VarC.f319083i));
                    st2Var.set(10, "tryGetFinderObjectFromMp");
                    if (!TextUtils.isEmpty(st2Var.getString(1))) {
                        w wVar = w.f214876a;
                        String string = st2Var.getString(1);
                        kotlin.jvm.internal.o.d(string);
                        d3 d3VarC = w.c(wVar, string, false, false, false, 14, null);
                        st2Var.set(1, d3VarC.field_mediaId);
                        if (com.tencent.mm.vfs.w6.k(d3VarC.D0())) {
                            st2Var.set(11, Long.valueOf(d3VarC.field_cacheSize));
                            st2Var.set(12, Long.valueOf(d3VarC.field_totalSize));
                            st2Var.set(13, Integer.valueOf(d3VarC.field_dynamicRangeType));
                            st2Var.set(14, Integer.valueOf(d3VarC.field_state));
                            st2Var.set(21, Boolean.valueOf(d3VarC.field_moovReady));
                        }
                    }
                }
                if (rVar != null) {
                    WebViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper webViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper = new WebViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper();
                    webViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper.f176794d = st2Var;
                    rVar.a(webViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper);
                    return;
                }
                return;
            }
        }
        m2.e("MicroMsg.WebViewVideoFinderActionHandler", "getFinderVideoInfo data invalid", null);
        if (rVar != null) {
            WebViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper webViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper2 = new WebViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper();
            webViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper2.f176794d = null;
            rVar.a(webViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper2);
        }
    }
}
