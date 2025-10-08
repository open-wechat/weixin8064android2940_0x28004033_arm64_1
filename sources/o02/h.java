package o02;

import com.tencent.mm.plugin.fav.offline.ui.FavOfflineWebViewUI;
import com.tencent.xweb.WebView;
import com.tencent.xweb.h1;

/* loaded from: classes6.dex */
public class h extends h1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FavOfflineWebViewUI f315862a;

    public h(FavOfflineWebViewUI favOfflineWebViewUI) {
        this.f315862a = favOfflineWebViewUI;
    }

    @Override // com.tencent.xweb.h1
    public void o(WebView webView, String str) {
        if (webView != null) {
            FavOfflineWebViewUI favOfflineWebViewUI = this.f315862a;
            if (favOfflineWebViewUI.f94722m) {
                webView.evaluateJavascript("javascript:function setJsAcion(){document.querySelectorAll('img').forEach(function(img){img.addEventListener('click',function(){window.java_obj.doImgPreview(img.src)}) });var div = document.createElement('div');\ndiv.innerHTML = '<div style=\"padding: 8px 16px 4px;background: #FFFFFF;\"><div style=\"padding:12px 16px;background: #F7F7F7;-webkit-border-radius:4px;border-radius:4px;color: rgba(0,0,0,.5);font-size:17px;line-height:1.4;\">\u5f53\u524d\u7f51\u7edc\u4e0d\u53ef\u7528\uff0c\u6b63\u5728\u4f7f\u7528\u79bb\u7ebf\u6a21\u5f0f\u9605\u8bfb</div></div>';\nvar parentNode = document.getElementById('js_article');\nvar oldNode = document.getElementsByClassName('rich_media_inner')[0];\nparentNode.insertBefore(div.firstChild, oldNode);}", null);
                webView.evaluateJavascript("javascript:setJsAcion()", null);
                favOfflineWebViewUI.f94722m = false;
            }
        }
    }
}
