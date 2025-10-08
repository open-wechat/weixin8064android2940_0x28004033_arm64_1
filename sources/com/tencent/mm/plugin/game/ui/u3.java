package com.tencent.mm.plugin.game.ui;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class u3 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f133333d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GameIndexListView f133334e;

    public u3(GameIndexListView gameIndexListView) {
        this.f133334e = gameIndexListView;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f133333d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((com.tencent.mm.plugin.game.model.c) this.f133333d.get(i16)).f131806a;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) throws Resources.NotFoundException {
        t3 t3Var = (t3) h3Var;
        com.tencent.mm.plugin.game.model.c cVar = (com.tencent.mm.plugin.game.model.c) this.f133333d.get(i16);
        if (cVar == null) {
            return;
        }
        int i17 = cVar.f131806a;
        if (i17 == 2000) {
            ((GameFeedModuleTitle) t3Var.f133310d).setData(cVar);
        }
        switch (i17) {
            case 1:
                ((GameFeedImageTextView) t3Var.f133310d).setData(cVar);
                break;
            case 2:
                ((GameFeedVideoView) t3Var.f133310d).setVideoData(cVar);
                break;
            case 3:
                ((GameFeedVideoView) t3Var.f133310d).setLiveData(cVar);
                break;
            case 4:
                ((GameFeedMatchView) t3Var.f133310d).setData(cVar);
                break;
            case 5:
                ((GameFeedGameTemplateView) t3Var.f133310d).setData(cVar);
                break;
            case 6:
                ((GameFeedNoGamePlayTemplate) t3Var.f133310d).setData(cVar);
                break;
            default:
                switch (i17) {
                    case 8:
                        ((GameFeedAddTopicView) t3Var.f133310d).setData(cVar);
                        break;
                    case 9:
                        ((GameFeedMoreGameEntranceView) t3Var.f133310d).setData(cVar);
                        break;
                    case 10:
                        ((GameFeedQipaiView) t3Var.f133310d).setData(cVar);
                        break;
                    default:
                        switch (i17) {
                            case 1000:
                                ((GameBestSellingTitle) t3Var.f133310d).setText(cVar.f131809d.f386907r.f386606e);
                                break;
                            case 1001:
                                ((GameBestSellingItemView) t3Var.f133310d).setData(cVar);
                                break;
                            case 1002:
                                ((GameBestSellingMore) t3Var.f133310d).setData(cVar);
                                break;
                        }
                }
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        View viewInflate;
        GameIndexListView gameIndexListView = this.f133334e;
        if (i16 != 2000) {
            switch (i16) {
                case 1:
                    viewInflate = LayoutInflater.from(gameIndexListView.f132425b2).inflate(R.layout.bfu, viewGroup, false);
                    break;
                case 2:
                case 3:
                    viewInflate = LayoutInflater.from(gameIndexListView.f132425b2).inflate(R.layout.f45200bg3, viewGroup, false);
                    break;
                case 4:
                    viewInflate = LayoutInflater.from(gameIndexListView.f132425b2).inflate(R.layout.bfw, viewGroup, false);
                    break;
                case 5:
                    viewInflate = LayoutInflater.from(gameIndexListView.f132425b2).inflate(R.layout.bft, viewGroup, false);
                    break;
                case 6:
                    viewInflate = LayoutInflater.from(gameIndexListView.f132425b2).inflate(R.layout.bfz, viewGroup, false);
                    break;
                default:
                    switch (i16) {
                        case 8:
                            viewInflate = LayoutInflater.from(gameIndexListView.f132425b2).inflate(R.layout.bfs, viewGroup, false);
                            break;
                        case 9:
                            viewInflate = LayoutInflater.from(gameIndexListView.f132425b2).inflate(R.layout.bfy, viewGroup, false);
                            break;
                        case 10:
                            viewInflate = LayoutInflater.from(gameIndexListView.f132425b2).inflate(R.layout.f45197bg0, viewGroup, false);
                            break;
                        default:
                            switch (i16) {
                                case 1000:
                                    viewInflate = LayoutInflater.from(gameIndexListView.f132425b2).inflate(R.layout.f45187be2, viewGroup, false);
                                    break;
                                case 1001:
                                    viewInflate = LayoutInflater.from(gameIndexListView.f132425b2).inflate(R.layout.f45185be0, viewGroup, false);
                                    break;
                                case 1002:
                                    viewInflate = LayoutInflater.from(gameIndexListView.f132425b2).inflate(R.layout.f45186be1, viewGroup, false);
                                    break;
                                default:
                                    viewInflate = new FrameLayout(gameIndexListView.getContext());
                                    break;
                            }
                    }
            }
        } else {
            viewInflate = LayoutInflater.from(gameIndexListView.f132425b2).inflate(R.layout.bfx, viewGroup, false);
        }
        return new t3(this, viewInflate);
    }
}
